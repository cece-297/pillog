package com.pillog.backend.member.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pillog.backend.member.model.dto.SafetyWarningDto;

@Mapper
public interface SafetyDao {
	List<SafetyWarningDto.DuplicateRow> findDuplicateNutrients(
			@Param("memberId") int memberId,
			@Param("candidateProductId") int candidateProductId);
	
	List<SafetyWarningDto.StateRow> findStateWarnings(
			@Param("memberId") int memberId,
			@Param("candidateProductId") int candidateProductId);
	
	List<SafetyWarningDto.InteractionRow> findInteractionWarnings(
			@Param("memberId") int memberId,
			@Param("candidateProductId") int candidateProductId);
}
