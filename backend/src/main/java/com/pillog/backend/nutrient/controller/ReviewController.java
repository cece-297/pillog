package com.pillog.backend.nutrient.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.Review;
import com.pillog.backend.nutrient.model.ReviewStatistic;
import com.pillog.backend.nutrient.service.ReviewService;

@RestController
@RequestMapping("/api/products/{productId}/reviews")
public class ReviewController {
	private final ReviewService service;
	
	public ReviewController(ReviewService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Review> getProductReview(@PathVariable Integer productId, @RequestParam(value = "sort", required = false) String sort) {
		return service.getProductReviews(productId, sort);
	}
	
	@GetMapping("/statistic")
	public ReviewStatistic getProductReviewStatistic(@PathVariable Integer productId) {
		return service.getProductReviewStatistic(productId);
	}
	
	
	@PutMapping("/{reviewId}")
	public ResponseEntity<Review> updateReview(@RequestBody Review review, 
												@PathVariable Integer reviewId,
												@AuthenticationPrincipal Integer memberId) {
		return ResponseEntity.ok().body(service.updateReview(review, reviewId, memberId));
	}
	
	@PostMapping
	public ResponseEntity<Review> postReview(@PathVariable Integer productId, @RequestBody Review review,
												@AuthenticationPrincipal Integer memberId) {
		review.setProductId(productId);
		return ResponseEntity.status(HttpStatus.CREATED).body(service.postReview(review, memberId));
	}
		
	@DeleteMapping("/{reviewId}")
	public ResponseEntity<Void> deleteReview(@PathVariable Integer reviewId, @AuthenticationPrincipal Integer memberId) {
		service.deleteReview(reviewId, memberId);
		return ResponseEntity.ok().build();
	}

}
