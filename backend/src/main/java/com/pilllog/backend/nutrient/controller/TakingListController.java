package com.pilllog.backend.nutrient.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pilllog.backend.nutrient.dto.TakingListDto;
import com.pilllog.backend.nutrient.dto.TakingListRequest;
import com.pilllog.backend.nutrient.service.TakingListService;

@RestController
@RequestMapping("/api/takinglist")
public class TakingListController {

	private final TakingListService takingListService;

	public TakingListController(TakingListService takingListService) {
		this.takingListService = takingListService;
	}

	// TODO: JWT가 완성되면 로그인한 회원 id를 토큰에서 꺼내도록 바꾸기 (지금은 임시로 1번 회원)
	private int currentMemberId() {
		return 1;
	}

	// GET /api/takinglist : 내 복용 목록
	@GetMapping
	public List<TakingListDto> getMyList() {
		return takingListService.getMyList(currentMemberId());
	}

	// POST /api/takinglist : 복용 목록에 추가  body: {"productId": 1}
	@PostMapping
	public void add(@RequestBody TakingListRequest request) {
		takingListService.add(currentMemberId(), request.getProductId());
	}

	// PATCH /api/takinglist/{productId} : 복용 중/중단 변경  body: {"isTaking": false}
	@PatchMapping("/{productId}")
	public void changeTaking(@PathVariable int productId, @RequestBody TakingListRequest request) {
		takingListService.changeTaking(currentMemberId(), productId, request.getIsTaking());
	}

	// DELETE /api/takinglist/{productId} : 복용 목록에서 삭제
	@DeleteMapping("/{productId}")
	public void remove(@PathVariable int productId) {
		takingListService.remove(currentMemberId(), productId);
	}
}
