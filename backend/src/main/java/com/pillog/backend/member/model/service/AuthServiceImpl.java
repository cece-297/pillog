package com.pillog.backend.member.model.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.pillog.backend.member.exception.BusinessException;
import com.pillog.backend.member.model.dao.MemberDao;
import com.pillog.backend.member.model.dto.AuthDto;
import com.pillog.backend.member.model.dto.MemberDto;
import com.pillog.backend.member.security.JwtTokenProvider;

@Service
public class AuthServiceImpl implements AuthService {

	private static final String PROVIDER_GOOGLE = "GOOGLE";
	
	private final MemberDao memberDao;
	private final JwtTokenProvider jwtTokenProvider;
	private final RestClient restClient;
	private final String googleClientId;
	
	public AuthServiceImpl(
			MemberDao memberDao,
			JwtTokenProvider jwtTokenProvider,
			@Value("${google.client-id}") String googleClientId
	) {
			this.memberDao = memberDao;
			this.jwtTokenProvider = jwtTokenProvider;
			this.restClient = RestClient.create();
			this.googleClientId = googleClientId;
	}
	
	@Override
	@Transactional
	public AuthDto.TokenResponse loginWithGoogle(String idToken) {
		AuthDto.GoogleTokenInfo tokenInfo = verifyGoogleIdToken(idToken);
		
		MemberDto member = memberDao.findByProviderAndProviderId(PROVIDER_GOOGLE, tokenInfo.getSub());
		boolean isNewMember = false;
		
		if (member == null) {
			String nickname = StringUtils.hasText(tokenInfo.getName())
					? tokenInfo.getName()
					: tokenInfo.getEmail().split("@")[0];
			
			member = MemberDto.builder()
					.provider(PROVIDER_GOOGLE)
					.providerId(tokenInfo.getSub())
					.nickname(nickname)
					.email(tokenInfo.getEmail())
					.profileImage(tokenInfo.getPicture())
					.build();
			
			memberDao.insertMember(member);
			isNewMember = true;
		}
		
		return AuthDto.TokenResponse.builder()
				.accessToken(jwtTokenProvider.createAccessToken(member.getMemberId()))
				.refreshToken(jwtTokenProvider.createRefreshToken(member.getMemberId()))
				.isNewMember(isNewMember)
				.memberId(member.getMemberId())
				.build();
	}
	
	@Override
	public AuthDto.TokenResponse reissueTokens(String refreshToken) {
		if (!jwtTokenProvider.validateToken(refreshToken)
				|| !"refresh".equals(jwtTokenProvider.getTokenType(refreshToken))) {
				throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_REFRESH_TOKEN", "유효하지 않은 리프레시 토큰입니다.");
		}
		
		Integer memberId = jwtTokenProvider.getMemberId(refreshToken);
		MemberDto member = memberDao.findById(memberId);
		if (member == null) {
			throw new BusinessException(HttpStatus.NOT_FOUND, "MEMBER_NOT_FOUND", "존재하지 않는 회원입니다.");
		}
		
		return AuthDto.TokenResponse.builder()
				.accessToken(jwtTokenProvider.createAccessToken(memberId))
				.refreshToken(jwtTokenProvider.createRefreshToken(memberId))
				.isNewMember(false)
				.memberId(memberId)
				.build();
	}
	
	private AuthDto.GoogleTokenInfo verifyGoogleIdToken(String idToken) {
		try {
			AuthDto.GoogleTokenInfo info = restClient.get()
					.uri("https://oauth2.googleapis.com/tokeninfo?id_token={idToken}", idToken)
					.retrieve()
					.body(AuthDto.GoogleTokenInfo.class);
			
			if (info == null
					|| !googleClientId.equals(info.getAud())
					|| !StringUtils.hasText(info.getSub())
					|| !StringUtils.hasText(info.getEmail())) {
					throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_GOOGLE_TOKEN", "구글 토큰 검증에 실패했습니다.");
			}
			return info;
		} catch (RestClientException e) {
			throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_GOOGLE_TOKEN", "유효하지 않거나 만료된 구글 토큰입니다.");
		}
	}
}
