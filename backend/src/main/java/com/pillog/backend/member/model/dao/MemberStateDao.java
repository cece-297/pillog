package com.pillog.backend.member.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
	
@Mapper
public interface MemberStateDao {
	
	List<Integer> findStateIdsByMemberId(@Param("memberId") Integer memberId);
	
	int countExistingStates(@Param("stateIds") List<Integer> stateIds);
	
	int deleteAllByMemberId(@Param("memberId") Integer memberId);
	
	int insertMemberStates(
			@Param("memberId") Integer memberId,
			@Param("stateIds") List<Integer> stateIds
	);
}


