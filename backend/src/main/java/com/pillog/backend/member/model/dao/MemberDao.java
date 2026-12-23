package com.pillog.backend.member.model.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pillog.backend.member.model.dto.MemberDto;

@Mapper
public interface MemberDao {
	
	MemberDto findByProviderAndProviderId(
			@Param("provider") String provider,
			@Param("providerId") String providerId
	);
	
	MemberDto findById(@Param("memberId") Integer memberId);
	
	int insertMember(MemberDto member);
	
	int updateMemberInfo(MemberDto member);

}
