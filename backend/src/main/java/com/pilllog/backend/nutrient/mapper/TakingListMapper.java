package com.pilllog.backend.nutrient.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pilllog.backend.nutrient.dto.TakingListDto;

@Mapper
public interface TakingListMapper {

	List<TakingListDto> findByMemberId(int memberId);

	int insert(@Param("memberId") int memberId, @Param("productId") int productId);

	int updateIsTaking(@Param("memberId") int memberId, @Param("productId") int productId,
			@Param("isTaking") boolean isTaking);

	int delete(@Param("memberId") int memberId, @Param("productId") int productId);
}
