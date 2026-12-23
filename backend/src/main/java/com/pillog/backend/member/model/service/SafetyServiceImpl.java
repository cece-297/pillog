package com.pillog.backend.member.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pillog.backend.member.model.dto.SafetyWarningDto;
import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.model.ProductCaution;

@Service
public class SafetyServiceImpl implements SafetyService {

	//제품에 붙은 주의(ProductService에서 selectCautionList로 세팅)를 상담용 경고로 바꿈
	@Override
	public List<SafetyWarningDto.Warning> checkProductSafety(ProductCard product) {
		List<SafetyWarningDto.Warning> warnings = new ArrayList<>();
		if (product.getCautions() == null) return warnings;
		
		for (ProductCaution caution : product.getCautions()) {
			warnings.add(SafetyWarningDto.Warning.builder()
					.type(toWarningType(caution.getCautionType()))
					.message(String.format("[%s] %s", caution.getCautionName(), caution.getCautionContent()))
					.build());
		}
		return warnings;
	}
	
	private String toWarningType(int cautionType) {
		return switch (cautionType) {
			case 1 -> "CONDITION"; //건강상태
			case 2 -> "INTERACTION"; //병용
			default -> "DUPLICATE"; //중복
		};
	}
}
