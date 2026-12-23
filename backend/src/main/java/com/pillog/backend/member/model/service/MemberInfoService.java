package com.pillog.backend.member.model.service;

import com.pillog.backend.member.model.dto.MemberInfoDto;

public interface MemberInfoService {
	
	MemberInfoDto.Response getMyInfo(Integer memberId);
	
	MemberInfoDto.Response updateMyInfo(Integer memberId, MemberInfoDto.UpdateRequest request);

}
