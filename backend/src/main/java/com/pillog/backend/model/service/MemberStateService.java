package com.pillog.backend.model.service;

import java.util.List;

import com.pillog.backend.model.dto.MemberStateDto;

public interface MemberStateService {
	
	MemberStateDto.StatesResponse updateMemberStates(Integer memberId, List<Integer> states);

}
