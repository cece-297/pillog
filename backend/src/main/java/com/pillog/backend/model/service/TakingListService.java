package com.pillog.backend.model.service;

import java.util.List;

import com.pillog.backend.model.dto.TakingListDto;

public interface TakingListService {

	TakingListDto.ItemResponse addTakingItem(Integer memberId, Integer productId, Boolean isTaking);
	List<TakingListDto.ListItemResponse> getTakingList(Integer memberId, Boolean isTaking);
	TakingListDto.ItemResponse updateTakingStatus(Integer memberId, Integer productId, Boolean isTaking);
	TakingListDto.DeleteResponse deleteTakingItem(Integer memberId, Integer productId);
	
}
