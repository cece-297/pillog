package com.pillog.backend.member.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pillog.backend.member.model.dto.ChatDto;

@Mapper
public interface ChatDao {
	void insertSession(ChatDto.SessionRow session);
	void insertMessage(ChatDto.MessageRow message);
	List<ChatDto.MessageRow> findRecentMessages(@Param("sessionId") Long sessionId, @Param("limit") int limit);
	
	List<ChatDto.RecommendProduct> searchCandidateProducts(
			@Param("keyword") String keyword,
			@Param("shapeName") String shapeName,
			@Param("maxPrice") Integer maxPrice);
}
