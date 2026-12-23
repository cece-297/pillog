package com.pillog.backend.nutrient.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pillog.backend.nutrient.exception.InvalidReview;
import com.pillog.backend.nutrient.exception.ProductNotFound;
import com.pillog.backend.nutrient.exception.ReviewAlreadyExists;
import com.pillog.backend.nutrient.exception.ReviewNotFound;
import com.pillog.backend.nutrient.mapper.ReviewMapper;
import com.pillog.backend.nutrient.model.Review;
import com.pillog.backend.nutrient.model.ReviewStatistic;

@Service
public class ReviewService {
	private final ReviewMapper mapper;
	
	public ReviewService(ReviewMapper mapper) {
		this.mapper = mapper;
	}
	
	public List<Review> getProductReviews(Integer productId, String sort) {
		return mapper.selectProductReviews(productId, sort);
	}
	
	public List<Review> getMemberReviews(Integer memberId, String sort) {
		return mapper.selectMemberReviews(memberId, sort);
	}
	
	public ReviewStatistic getProductReviewStatistic(Integer productId) {
		return mapper.selectProductReviewStatistic(productId);
	}
	
	@Transactional
	public Review updateReview(Review review, Integer reviewId, Integer memberId) {
		isValid(review);
		
		if (0 == mapper.update(review, reviewId, memberId)) {
			throw new ReviewNotFound("찾을 수 없는 리뷰id : " + reviewId);
		}
		
		Review nReview = mapper.selectById(reviewId);
		
		//수정된 리뷰 반환
		return nReview;
	}
	
	
	@Transactional
	public Review postReview(Review review, Integer memberId) {
		isValid(review);
		
		try {
			mapper.insert(review, memberId);
		} catch (DuplicateKeyException e) {
			throw new ReviewAlreadyExists("이미 이 제품에 작성한 리뷰가 있습니다");
		} catch (DataIntegrityViolationException e) { 
			//not null 위반
			throw new ProductNotFound("찾을 수 없는 제품id : " + review.getProductId());
		}
		
		//생성된 키 review객체에 세팅됨
		return mapper.selectById(review.getReviewId());
	}
	
	public void deleteReview(Integer reviewId, Integer memberId) {
		if (0 == mapper.delete(reviewId, memberId)) {
			throw new ReviewNotFound("찾을 수 없는 리뷰id : " + reviewId);
		}
		
		return;
	}
	
	
	private void isValid(Review review) {
		if(review.getRating() == null) throw new InvalidReview("별점은 필수입니다");
		
		if (review.getRating() != 1 &&
			review.getRating() != 2 &&
			review.getRating() != 3 &&
			review.getRating() != 4 &&
			review.getRating() != 5) throw new InvalidReview("별점은 1에서 5까지의 자연수만 가능합니다");
		
		
		if(review.getContent() == null || review.getContent().isBlank()) throw new InvalidReview("내용은 필수입니다");
		
		if(review.getContent().length() > 1000 ||
			review.getContent().strip().length() < 10) throw new InvalidReview("내용은 앞뒤 공백을 빼고 10자 이상, 전체 1000자 이하여야 합니다");
	}
}
