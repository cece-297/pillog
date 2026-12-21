package com.pillog.backend.model.service;

import java.util.List;

import com.pillog.backend.model.dto.SafetyWarningDto;

public interface SafetyService {
	List<SafetyWarningDto.Warning> checkProductSafety(int memberId, int candidateProductId);
}
