package com.pillog.backend.member.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pillog.backend.member.model.dto.TakingListDto;

@Mapper
public interface TakingListDao {
	
	int countProductById(@Param("productId") Integer productId);
	
	int countTakingItem(
			@Param("memberId") Integer memberId,
			@Param("productId") Integer productId
	);
	
	int insertTakingItem(
			@Param("memberId") Integer memberId,
			@Param("productId") Integer productId,
			@Param("isTaking") boolean isTaking
	);
	
	TakingListDto.ItemResponse findTakingItem(
			@Param("memberId") Integer memberId,
			@Param("productId") Integer productId
	);
	
	List<TakingListDto.ListItemResponse> findTakingList(
			@Param("memberId") Integer memberId,
			@Param("isTaking") Boolean isTaking
	);
	
	int updateTakingStatus(
			@Param("memberId") Integer memberId,
			@Param("productId") Integer productId,
			@Param("isTaking") boolean isTaking
	);
	
	int deleteTakingItem(
			@Param("memberId") Integer memberId,
			@Param("productId") Integer productId
	);

}
