package com.pillog.backend.member.model.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pillog.backend.member.exception.BusinessException;
import com.pillog.backend.member.model.dao.MemberDao;
import com.pillog.backend.member.model.dao.MemberStateDao;
import com.pillog.backend.member.model.dto.MemberDto;
import com.pillog.backend.member.model.dto.MemberInfoDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberInfoServiceImpl implements MemberInfoService {
	
	private static final int MAX_NICKNAME_LENGTH = 12;
	
	private final MemberDao memberDao;
	private final MemberStateDao memberStateDao;
	private final MemberStateService memberStateService;
	
	@Override
	public MemberInfoDto.Response getMyInfo(Integer memberId) {
		MemberDto member = findMember(memberId);
		
		return MemberInfoDto.Response.builder()
				.nickname(member.getNickname())
				.email(member.getEmail())
				.profileImage(member.getProfileImage())
				.gender(member.getGender())
				.birth(member.getBirth())
				.height(member.getHeight())
				.weight(member.getWeight())
				.states(memberStateDao.findStateIdsByMemberId(memberId))
				.build();
	}
	
	// 정보와 건강 상태를 한 트랜잭션으로 저장함
	@Override
	@Transactional
	public MemberInfoDto.Response updateMyInfo(Integer memberId, MemberInfoDto.UpdateRequest request) {
		MemberDto member = findMember(memberId);
		
		if (request.getNickname() != null) {
			member.setNickname(validateNickname(request.getNickname()));
		}
		member.setGender(request.getGender());
		member.setHeight(request.getHeight());
		member.setWeight(request.getWeight());
		memberDao.updateMemberInfo(member);
		
		if (request.getStates() != null) {
			memberStateService.updateMemberStates(memberId, request.getStates());
		}
		
		return getMyInfo(memberId);
	}
	
	private MemberDto findMember(Integer memberId) {
		MemberDto member = memberDao.findById(memberId);
		if (member == null) {
			throw new BusinessException(HttpStatus.NOT_FOUND, "MEMBER_NOT_FOUND", "존재하지 않는 회원입니다.");
		}
		return member;
	}
	
	private String validateNickname(String nickname) {
		String trimmed = nickname.strip();
		if (trimmed.isEmpty() || trimmed.length() > MAX_NICKNAME_LENGTH) {
			throw new BusinessException(HttpStatus.BAD_REQUEST, "INVALID_NICKNAME", "닉네임은 1자에서 12자 사이여야 합니다.");
		}
		return trimmed;
	}

}
