package com.pillog.backend.member.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class AuthDto {
	
	@Getter
	@Setter
	@NoArgsConstructor
	public static class GoogleLoginRequest {
		@NotBlank(message = "idToken은 필수입니다.")
		private String idToken;
	}
	
	@Getter
	@Setter
	@NoArgsConstructor
	public static class RefreshTokenRequest {
		@NotBlank(message = "refreshToken은 필수입니다.")
		private String refreshToken;
	}
	
	@Getter
	@Builder
	@AllArgsConstructor
	public static class TokenResponse {
		private String accessToken;
		private String refreshToken;
		private Boolean isNewMember;
		private Integer memberId;
	}
	
	@Getter
	@Setter
	@NoArgsConstructor
	public static class GoogleTokenInfo {
		private String aud;
		private String sub;
		private String email;
		private String name;
		private String picture;
	}

}
