package com.pillog.backend.nutrient.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.Review;
import com.pillog.backend.nutrient.service.ReviewService;

@RestController
@RequestMapping("/members/me/reviews")
public class MyReviewController {
	private final ReviewService service;
	
	public MyReviewController(ReviewService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Review> getMyReviews(@AuthenticationPrincipal Integer memberId, @RequestParam(value = "sort", required = false) String sort) {
		return service.getMemberReviews(memberId, sort);
	}
}
