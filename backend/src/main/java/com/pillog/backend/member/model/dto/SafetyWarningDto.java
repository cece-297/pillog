package com.pillog.backend.member.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class SafetyWarningDto {
	
	@Getter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Warning {
		private String type;
		private String message;
	}
	
	@Getter
	@Setter
	public static class DuplicateRow {
		private String nutrientName;
		private String takingProductName;
	}
	
	@Getter
	@Setter
	public static class StateRow {
		private String stateName;
		private String nutrientName;
		private String cautionDesc;
	}
	
	@Getter
	@Setter
	public static class InteractionRow {
		private String myNutrient;
		private String candidateNutrient;
	}

}
