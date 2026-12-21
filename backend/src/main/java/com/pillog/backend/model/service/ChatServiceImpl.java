package com.pillog.backend.model.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Value;

import com.pillog.backend.model.dao.ChatDao;
import com.pillog.backend.model.dto.ChatDto;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

public class ChatServiceImpl implements ChatService {

	private final ChatDao chatDao;
	private final SafetyService safetyService;
	private final ObjectMapper objectMapper = new ObjectMapper();
	
	@Value("${openai.api-key}")
	private String apiKey;
	
	@Value("${openai.model:gpt-4o-mini}")
	private String model;
	
	@Override
	public ChatDto.Response processChat(int memberId, ChatDto.Request req) {
		Long sessionId = req.getSessionId();
		if (sessionId == null) {
			String title = req.getMessage().length() > 20 ? req.getMessage().substring(0, 20) : req.getMessage();
			ChatDto.SessionRow session = ChatDto.SessionRow.builder()
					.memberId(memberId).title(title).build();
			chatDao.insertSession(session);
			sessionId = session.getSessionId();
		}
		
		String userContent = req.getMessage();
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
					"clarificationReply": "추가 질문 문장 (needMoreInfo가 true일 때만),
					"options": ["선택지1", "선택지2", "선탵ㄱ지3"],
					"keyword": "검색할 핵심 성분명 또는 증상 키워드 1개 (예: 비타민C, 피로, 눈)",
					"shapeName": "선호 제형 (정제/캡슐/액상 등, 없으면 null)",
					"maxPrice": 최대가격 숫자 (없으면 null)
				}
				규칙:
				- 증상만 말했거냐(예: 피로해) 제형/세부조건이 전혀 없으면 needMoreInfo를 true로 두고 1회만 역질문해.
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
			
			String keyword = analysis.path("keyword").asText(null);
			String shapeName = analysis.path("shapeName").isNull() ? null : analysis.path("shapeName").asText();
			Integer maxPrice = analysis.path("maxPrice").isNull() ? null : analysis.path("maxPrice").asInt();
			
			List<ChatDto.RecommendProduct> candidates = chatDto.searchCandidateProducts(keyword, shapeName, maxPrice);
			
			List<SafetyWarningDto.Warning> allWarnings = new ArrayList<>();
			List<ChatDto.RecommendProduct> safeProducts = new ArrayList<>();
		}
	}
}
