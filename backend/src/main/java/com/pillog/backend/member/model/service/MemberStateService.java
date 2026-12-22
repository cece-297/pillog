package com.pillog.backend.member.model.service;

import java.util.List;

import com.pillog.backend.member.model.dto.MemberStateDto;

public interface MemberStateService {
	
	MemberStateDto.StatesResponse updateMemberStates(Integer memberId, List<Integer> states);

}
