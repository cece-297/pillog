package com.pillog.backend.nutrient.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pillog.backend.nutrient.model.Review;
import com.pillog.backend.nutrient.model.ReviewStatistic;

@Mapper
public interface ReviewMapper {
	public List<Review> selectProductReviews(@Param("productId") int productId, String sort);
	
	public ReviewStatistic selectProductReviewStatistic(@Param("productId") int productId);
	
	public List<Review> selectMemberReviews(@Param("memberId") int memberId, String sort);
	
	public Review selectById(@Param("reviewId") int reveiwId);


	//수정된 줄 수 반환
	public int update(Review review, @Param("reviewId") Integer reviewId, @Param("memberId") Integer memberId);
	
	public void insert(Review review, @Param("memberId") Integer memberId);
	
	public int delete(@Param("reviewId") Integer reviewId, @Param("memberId") Integer memberId);
}
