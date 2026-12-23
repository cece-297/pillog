package com.pillog.backend.member.model.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class MemberStateDto {
	
	@Getter
	@Setter
	@NoArgsConstructor
	public static class UpdateStatesRequest {
		@NotNull(message = "states는 null일 수 없습니다.")
		private List<Integer> states;
	}
	
	@Getter
	@AllArgsConstructor
	public static class StatesResponse {
		private List<Integer> states;
	}

}
