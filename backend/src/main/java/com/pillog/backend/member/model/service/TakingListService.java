package com.pillog.backend.member.model.service;

import com.pillog.backend.member.model.dto.TakingListDto;

public interface TakingListService {

	TakingListDto.ItemResponse addTakingItem(Integer memberId, Integer productId, Boolean isTaking);
	TakingListDto.ListResponse getTakingList(Integer memberId);
	TakingListDto.ItemResponse updateTakingStatus(Integer memberId, Integer productId, Boolean isTaking);
	TakingListDto.DeleteResponse deleteTakingItem(Integer memberId, Integer productId);
	
}
