package com.pillog.backend.member.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.member.model.dto.AuthDto;
import com.pillog.backend.member.model.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<AuthDto.TokenResponse> login(@Valid @RequestBody AuthDto.GoogleLoginRequest request) {
		return ResponseEntity.ok(authService.loginWithGoogle(request.getIdToken()));
	}

	@PostMapping("/refresh")
	public ResponseEntity<AuthDto.TokenResponse> refresh(@Valid @RequestBody AuthDto.RefreshTokenRequest request) {
		return ResponseEntity.ok(authService.reissueTokens(request.getRefreshToken()));
	}
}
