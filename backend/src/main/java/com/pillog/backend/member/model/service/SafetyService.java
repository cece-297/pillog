package com.pillog.backend.member.model.service;

import java.util.List;

import com.pillog.backend.member.model.dto.SafetyWarningDto;
import com.pillog.backend.nutrient.model.ProductCard;

public interface SafetyService {
	List<SafetyWarningDto.Warning> checkProductSafety(ProductCard product);
}
