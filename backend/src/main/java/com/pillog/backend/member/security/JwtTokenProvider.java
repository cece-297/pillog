package com.pillog.backend.member.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

	private final SecretKey secretKey;
	private final long accessExpirationMs;
	private final long refreshExpirationMs;
	
	public JwtTokenProvider(
			@Value("${jwt.secret}") String secret,
			@Value("${jwt.access-expiration-ms}") long accessExpirationMs,
			@Value("${jwt.refresh-expiration-ms}") long refreshExpirationMs
	) {
			this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
			this.accessExpirationMs = accessExpirationMs;
			this.refreshExpirationMs = refreshExpirationMs;
	}
	
	public String createAccessToken(Integer memberId) {
		return createToken(memberId, "access", accessExpirationMs);
	}
	
	public String createRefreshToken(Integer memberId) {
		return createToken(memberId, "refresh", refreshExpirationMs);
	}
	
	private String createToken(Integer memberId, String tokenType, long expirationMs) {
		Date now = new Date();
		Date expiry = new Date(now.getTime() + expirationMs);
		
		return Jwts.builder()
			.subject(String.valueOf(memberId))
			.claim("type", tokenType)
			.issuedAt(now)
			.expiration(expiry)
			.signWith(secretKey)
			.compact();
	}
	
	public Claims parseClaims(String token) {
		return Jwts.parser()
			.verifyWith(secretKey)
			.build()
			.parseSignedClaims(token)
			.getPayload();
	}
	
	public Integer getMemberId(String token) {
		String subject = parseClaims(token).getSubject();
		return Integer.valueOf(subject);
	}
	
	public String getTokenType(String token) {
		return parseClaims(token).get("type", String.class);
	}
	
	public boolean validateToken(String token) {
		try {
			parseClaims(token);
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}
}
