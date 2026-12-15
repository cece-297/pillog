package com.pillog.backend.model.service;

import com.pillog.backend.model.dto.AuthDto;

public interface AuthService {
	AuthDto.TokenResponse loginWithGoogle(String idToken);
	AuthDto.TokenResponse reissueTokens(String refreshToken);
}
