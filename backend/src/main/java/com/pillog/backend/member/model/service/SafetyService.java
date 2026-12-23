package com.pillog.backend.member.model.service;

import java.util.List;

import com.pillog.backend.member.model.dto.SafetyWarningDto;

public interface SafetyService {
	List<SafetyWarningDto.Warning> checkProductSafety(int memberId, int candidateProductId);
}
