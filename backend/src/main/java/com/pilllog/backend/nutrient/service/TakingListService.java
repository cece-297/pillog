package com.pilllog.backend.nutrient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pilllog.backend.nutrient.dto.TakingListDto;
import com.pilllog.backend.nutrient.mapper.TakingListMapper;

@Service
public class TakingListService {

	private final TakingListMapper takingListMapper;

	public TakingListService(TakingListMapper takingListMapper) {
		this.takingListMapper = takingListMapper;
	}

	public List<TakingListDto> getMyList(int memberId) {
		return takingListMapper.findByMemberId(memberId);
	}

	public void add(int memberId, int productId) {
		takingListMapper.insert(memberId, productId);
	}

	public void changeTaking(int memberId, int productId, boolean isTaking) {
		takingListMapper.updateIsTaking(memberId, productId, isTaking);
	}

	public void remove(int memberId, int productId) {
		takingListMapper.delete(memberId, productId);
	}
}
