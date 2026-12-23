package com.pillog.backend.member.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class SafetyWarningDto {
	
	@Getter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Warning {
		private String type;
		private String message;
	}

}
