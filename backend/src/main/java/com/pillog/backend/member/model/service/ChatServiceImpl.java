package com.pillog.backend.member.model.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.pillog.backend.member.model.dao.ChatDao;
import com.pillog.backend.member.model.dto.ChatDto;
import com.pillog.backend.member.model.dto.SafetyWarningDto;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

	private final ChatDao chatDao;
	private final SafetyService safetyService;
	private final ObjectMapper objectMapper = new ObjectMapper();

	@Value("${gms.openai.base-url}")
	private String baseUrl;

	@Value("${gms.openai.api-key}")
	private String apiKey;

	@Value("${gms.openai.model:gpt-4o-mini}")
	private String model;

	@Override
	public ChatDto.Response processChat(int memberId, ChatDto.Request req) {
		Long sessionId = req.getSessionId();
		String safeMessage = req.getMessage() == null ? "" : req.getMessage();

		if (sessionId == null) {
			String title = safeMessage.length() > 20 ? safeMessage.substring(0, 20) : safeMessage;
			ChatDto.SessionRow session = ChatDto.SessionRow.builder()
					.memberId(memberId).title(title).build();
			chatDao.insertSession(session);
			sessionId = session.getSessionId();
		}

		String userContent = safeMessage;
		if (req.getSelectedOptions() != null && !req.getSelectedOptions().isEmpty()) {
			userContent += " [선택: " + String.join(", ", req.getSelectedOptions()) + "]";
		}
		chatDao.insertMessage(ChatDto.MessageRow.builder()
				.sessionId(sessionId).sender("USER").content(userContent).build());

		List<ChatDto.MessageRow> history = chatDao.findRecentMessages(sessionId, 6);
		Collections.reverse(history);

		String extractPrompt = """
				너는 영양제 상담 AI '필로그'의 조건 분석기야.
				대화 내역을 보고 반드시 아래 JSON 형식으로만 답해.
				{
					"needMoreInfo": true/false,
					"clarificationReply": "추가 질문 문장 (needMoreInfo가 true일 때만)",
					"options": ["선택지1", "선택지2", "선택지3"],
					"keyword": "검색할 핵심 성분명 또는 증상 키워드 1개 (예: 비타민C, 피로, 눈)",
					"shapeName": "선호 제형 (정제/캡슐/액상 등, 없으면 null)",
					"maxPrice": 최대가격 숫자 (없으면 null)
				}
				규칙:
				- 증상만 말했거나(예: 피로해) 제형/세부조건이 전혀 없으면 needMoreInfo를 true로 두고 1회만 역질문해.
				- 이미 대화에서 조건을 선택했거나 "아무거나/추천해줘"라고 하면 needMoreInfo를 false로 둬.
				""";

		JsonNode analysis = callOpenAiJson(extractPrompt, buildHistoryText(history));

		if (analysis.path("needMoreInfo").asBoolean(false)) {
			String reply = analysis.path("clarificationReply").asText("원하시는 제형이나 세부 증상을 알려주세요.");
			List<String> options = new ArrayList<>();
			analysis.path("options").forEach(n -> options.add(n.asText()));

			ChatDto.Response res = ChatDto.Response.builder()
					.sessionId(sessionId)
					.reply(reply)
					.options(options)
					.warnings(List.of())
					.recommendProducts(List.of())
					.references(List.of())
					.build();
			saveAssistantMessage(sessionId, reply, res);
			return res;
		}

		String keyword = getTextOrNull(analysis.path("keyword"));
		String shapeName = getTextOrNull(analysis.path("shapeName"));
		JsonNode maxPriceNode = analysis.path("maxPrice");
		Integer maxPrice = maxPriceNode.isNumber() ? maxPriceNode.asInt() : null;

		List<ChatDto.RecommendProduct> candidates = chatDao.searchCandidateProducts(keyword, shapeName, maxPrice);
		if (candidates.isEmpty() && (shapeName != null || maxPrice != null)) {
			candidates = chatDao.searchCandidateProducts(keyword, null, null);
		}

		List<SafetyWarningDto.Warning> conditionWarnings = new ArrayList<>();
		Map<Long, ChatDto.RecommendProduct> safeProductMap = new LinkedHashMap<>();
		Map<Long, List<SafetyWarningDto.Warning>> safeWarningsMap = new LinkedHashMap<>();

		for (ChatDto.RecommendProduct product : candidates) {
			List<SafetyWarningDto.Warning> productWarnings =
					safetyService.checkProductSafety(memberId, product.getProductId());

			boolean hasConditionConflict = productWarnings.stream()
					.anyMatch(w -> "CONDITION".equals(w.getType()));

			if (hasConditionConflict) {
				productWarnings.stream()
						.filter(w -> "CONDITION".equals(w.getType()))
						.forEach(conditionWarnings::add);
			} else {
				long productId = Long.valueOf(product.getProductId());
				safeProductMap.put(productId, product);
				safeWarningsMap.put(productId, productWarnings);
			}
		}

		List<ChatDto.RecommendProduct> safeCandidates = new ArrayList<>(safeProductMap.values());

		String answerPrompt = """
				너는 영양제 상담 AI '필로그'야.
				반드시 제공된 [안전 후보 제품]과 [안전성 경고] 데이터만 근거로 답변하고, DB에 없는 제품은 절대 지어내지 마.
				개별 성분 함량 숫자는 DB에 없으므로 mg 단위 합산을 추측하지 마.
				질병을 '치료/완치'한다는 표현은 쓰지 말고 '~에 도움을 줄 수 있습니다'로 표현해.
				[안전 후보 제품] 중에서 사용자 대화와 조건에 가장 잘 맞는 제품을 최대 3개까지 골라 productId를 배열로 반환해.
				적합한 후보가 없거나 [안전 후보 제품]이 비어 있으면 recommendedProductIds는 빈 배열 []로 반환해.
				반드시 아래 JSON 형식으로만 답해:
				{
					"reply": "사용자에게 친절하고 쉬운 한국어 답변",
					"recommendedProductIds": [101, 205],
					"references": ["참고 근거 1", "참고 근거 2"]
				}
				""";

		String contextForAnswer = String.format("""
				[최근 대화]
				%s
				[안전 후보 제품]
				%s
				[후보별 주의 경고]
				%s
				[기저질환 충돌로 제외된 경고]
				%s
				""",
				buildHistoryText(history),
				toJson(safeCandidates),
				toJson(safeWarningsMap),
				toJson(conditionWarnings));

		JsonNode finalJson = callOpenAiJson(answerPrompt, contextForAnswer);
		String finalReply = finalJson.path("reply").asText("조건에 맞는 영양제를 찾아보았습니다.");

		List<ChatDto.RecommendProduct> recommendedProducts = new ArrayList<>();
		Set<Long> selectedIds = new LinkedHashSet<>();

		JsonNode idArray = finalJson.path("recommendedProductIds");
		if (idArray.isArray()) {
			for (JsonNode idNode : idArray) {
				if (recommendedProducts.size() >= 3) {
					break;
				}
				Long pid = parseProductId(idNode);
				if (pid != null && safeProductMap.containsKey(pid) && selectedIds.add(pid)) {
					recommendedProducts.add(safeProductMap.get(pid));
				}
			}
		}

		if (recommendedProducts.isEmpty() && !safeCandidates.isEmpty()) {
			for (int i = 0; i < Math.min(3, safeCandidates.size()); i++) {
				ChatDto.RecommendProduct fallback = safeCandidates.get(i);
				recommendedProducts.add(fallback);
				selectedIds.add(Long.valueOf(fallback.getProductId()));
			}
		}

		List<SafetyWarningDto.Warning> finalWarnings = new ArrayList<>(conditionWarnings);
		for (Long pid : selectedIds) {
			List<SafetyWarningDto.Warning> warnings = safeWarningsMap.get(pid);
			if (warnings != null) {
				finalWarnings.addAll(warnings);
			}
		}

		List<String> references = new ArrayList<>();
		finalJson.path("references").forEach(n -> references.add(n.asText()));

		ChatDto.Response response = ChatDto.Response.builder()
				.sessionId(sessionId)
				.reply(finalReply)
				.options(List.of())
				.warnings(finalWarnings)
				.recommendProducts(recommendedProducts)
				.references(references)
				.build();

		saveAssistantMessage(sessionId, finalReply, response);
		return response;
	}

	private String getTextOrNull(JsonNode node) {
		if (node == null || node.isMissingNode() || node.isNull()) {
			return null;
		}
		String text = node.asText().trim();
		return text.isEmpty() || "null".equalsIgnoreCase(text) ? null : text;
	}

	private Long parseProductId(JsonNode node) {
		if (node == null || node.isMissingNode() || node.isNull()) {
			return null;
		}
		if (node.isNumber()) {
			return node.asLong();
		}
		try {
			return Long.parseLong(node.asText().trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	private JsonNode callOpenAiJson(String systemPrompt, String userPrompt) {
		try {
			RestClient restClient = RestClient.create(baseUrl);
			Map<String, Object> body = Map.of(
					"model", model,
					"response_format", Map.of("type", "json_object"),
					"messages", List.of(
							Map.of("role", "system", "content", systemPrompt),
							Map.of("role", "user", "content", userPrompt)
					)
			);

			String rawResponse = restClient.post()
					.uri("/chat/completions")
					.header("Authorization", "Bearer " + apiKey)
					.contentType(MediaType.APPLICATION_JSON)
					.body(body)
					.retrieve()
					.body(String.class);

			JsonNode root = objectMapper.readTree(rawResponse);
			String content = root.path("choices").path(0).path("message").path("content").asText();
			return objectMapper.readTree(content);
		} catch (Exception e) {
			throw new RuntimeException("OpenAI AI 호출 실패: " + e.getMessage(), e);
		}
	}

	private String buildHistoryText(List<ChatDto.MessageRow> history) {
		StringBuilder sb = new StringBuilder();
		for (ChatDto.MessageRow row : history) {
			sb.append(row.getSender()).append(": ").append(row.getContent()).append("\n");
		}
		return sb.toString();
	}

	private void saveAssistantMessage(Long sessionId, String reply, ChatDto.Response res) {
		chatDao.insertMessage(ChatDto.MessageRow.builder()
				.sessionId(sessionId)
				.sender("ASSISTANT")
				.content(reply)
				.metadata(toJson(res))
				.build());
	}

	private String toJson(Object obj) {
		try {
			return objectMapper.writeValueAsString(obj);
		} catch (Exception e) {
			return "{}";
		}
	}
}