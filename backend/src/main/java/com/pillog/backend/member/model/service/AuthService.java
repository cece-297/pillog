package com.pillog.backend.member.model.service;

import com.pillog.backend.member.model.dto.AuthDto;

public interface AuthService {
	AuthDto.TokenResponse loginWithGoogle(String idToken);
	AuthDto.TokenResponse reissueTokens(String refreshToken);
}
