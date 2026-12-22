package com.pillog.backend.member.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pillog.backend.member.model.dao.SafetyDao;
import com.pillog.backend.member.model.dto.SafetyWarningDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SafetyServiceImpl implements SafetyService {

	private final SafetyDao safetyDao;
	
	@Override
	public List<SafetyWarningDto.Warning> checkProductSafety(int memberId,int candidateProductId) {
		List<SafetyWarningDto.Warning> warnings = new ArrayList<>();
		
		for(SafetyWarningDto.StateRow row : safetyDao.findStateWarnings(memberId, candidateProductId)) {
			String desc = (row.getCautionDesc() != null && !row.getCautionDesc().isBlank())
					? " (" + row.getCautionDesc() + ")" : "";
			warnings.add(SafetyWarningDto.Warning.builder()
					.type("CONDITION")
					.message(String.format("등록하신 '%s' 정보와 관련해 [%s] 성분 주의가 필요합니다.%s",
							row.getStateName(), row.getNutrientName(), desc))
					.build());
		}
		
		for(SafetyWarningDto.InteractionRow row : safetyDao.findInteractionWarnings(memberId, candidateProductId)) {
			warnings.add(SafetyWarningDto.Warning.builder()
					.type("INTERACTION")
					.message(String.format("복용 중인 [%s] 성분과 [%s] 성분은 함께 섭취 시 주의가 필요합니다.",
							row.getMyNutrient(), row.getCandidateNutrient()))
					.build());
		}
		
		for(SafetyWarningDto.DuplicateRow row : safetyDao.findDuplicateNutrients(memberId, candidateProductId)) {
			warnings.add(SafetyWarningDto.Warning.builder()
					.type("DUPLICATE")
					.message(String.format("복용 중인 '%s'과 [%s] 성분이 중복됩니다. 일일 상한섭취량을 넘지 않도록 제품 라벨을 확인해 주세요.",
							row.getTakingProductName(), row.getNutrientName()))
					.build());
		}
		return warnings;
	}
}
