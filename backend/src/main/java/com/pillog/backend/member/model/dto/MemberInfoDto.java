package com.pillog.backend.member.model.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class MemberInfoDto {
	
	// nickname, states는 null이면 그대로 두고, gender, height, weight는 null이면 비움
	@Getter
	@Setter
	@NoArgsConstructor
	public static class UpdateRequest {
		private String nickname;
		
		@Pattern(regexp = "[FM]", message = "성별은 F 또는 M만 가능합니다.")
		private String gender;
		
		@Min(value = 50, message = "키는 50cm에서 250cm 사이여야 합니다.")
		@Max(value = 250, message = "키는 50cm에서 250cm 사이여야 합니다.")
		private Integer height;
		
		@Min(value = 10, message = "몸무게는 10kg에서 300kg 사이여야 합니다.")
		@Max(value = 300, message = "몸무게는 10kg에서 300kg 사이여야 합니다.")
		private Integer weight;
		
		private List<Integer> states;
	}
	
	@Getter
	@Builder
	public static class Response {
		private String nickname;
		private String email;
		private String profileImage;
		private String gender;
		@JsonFormat(pattern = "yyyy-MM-dd")
		private LocalDateTime birth;
		private Integer height;
		private Integer weight;
		private List<Integer> states;
	}

}
