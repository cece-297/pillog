package com.pillog.backend.member.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.member.model.dto.MemberInfoDto;
import com.pillog.backend.member.model.dto.MemberStateDto;
import com.pillog.backend.member.model.dto.TakingListDto;
import com.pillog.backend.member.model.service.MemberInfoService;
import com.pillog.backend.member.model.service.MemberStateService;
import com.pillog.backend.member.model.service.TakingListService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

	private final MemberInfoService memberInfoService;
	private final MemberStateService memberStateService;
	private final TakingListService takingListService;
	
	@GetMapping("/me")
	public ResponseEntity<MemberInfoDto.Response> getMyInfo(@AuthenticationPrincipal Integer memberId) {
		return ResponseEntity.ok(memberInfoService.getMyInfo(memberId));
	}
	
	@PatchMapping("/me")
	public ResponseEntity<MemberInfoDto.Response> updateMyInfo(
			@AuthenticationPrincipal Integer memberId,
			@Valid @RequestBody MemberInfoDto.UpdateRequest request
	) {
		return ResponseEntity.ok(memberInfoService.updateMyInfo(memberId, request));
	}
	
	@PutMapping("/me/states")
	public ResponseEntity<MemberStateDto.StatesResponse> updateMyStates(
			@AuthenticationPrincipal Integer memberId,
			@Valid @RequestBody MemberStateDto.UpdateStatesRequest request
	) {
		return ResponseEntity.ok(memberStateService.updateMemberStates(memberId, request.getStates()));
	}
	
	@PostMapping("/me/takingList/{productId}")
	public ResponseEntity<TakingListDto.ItemResponse> addTakingItem(
			@AuthenticationPrincipal Integer memberId,
			@PathVariable Integer productId,
			@RequestBody(required = false) TakingListDto.CreateRequest request
	) {
		Boolean isTaking = (request != null) ? request.getIsTaking() : true;
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(takingListService.addTakingItem(memberId, productId, isTaking));
	}
	
	@GetMapping("/me/takingList")
	public ResponseEntity<TakingListDto.ListResponse> getTakingList(
			@AuthenticationPrincipal Integer memberId
	) {
		return ResponseEntity.ok(takingListService.getTakingList(memberId));
	}
	
	@PatchMapping("/me/takingList/{productId}")
	public ResponseEntity<TakingListDto.ItemResponse> updateTakingStatus(
		@AuthenticationPrincipal Integer memberId,
		@PathVariable Integer productId,
		@Valid @RequestBody TakingListDto.UpdateRequest request
	) {
		return ResponseEntity.ok(
			takingListService.updateTakingStatus(memberId, productId, request.getIsTaking())
		);
	}
	
	@DeleteMapping("/me/takingList/{productId}")
	public ResponseEntity<TakingListDto.DeleteResponse> deleteTakingItem(
			@AuthenticationPrincipal Integer memberId,
			@PathVariable Integer productId
	) {
		return ResponseEntity.ok(takingListService.deleteTakingItem(memberId, productId));
	}
	
}
