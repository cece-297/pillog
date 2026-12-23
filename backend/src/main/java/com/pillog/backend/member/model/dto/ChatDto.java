package com.pillog.backend.member.model.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class ChatDto {
	
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Request {
		private Long sessionId;
		private String message;
		private List<String> selectedOptions;
	}
	
	@Getter
	@Setter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Response {
		private Long sessionId;
		private String reply;
		private List<String> options;
		private List<SafetyWarningDto.Warning> warnings;
		private List<RecommendProduct> recommendProducts;
		private List<String> references;
	}
	
	@Getter
	@Setter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class RecommendProduct {
		private int productId;
		private String productName;
		private String brandName;
		private Integer price;
		private Double ratingAvg;
	}
	
	@Getter
	@Setter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class SessionRow {
		private Long sessionId;
		private int memberId;
		private String title;
	}
	
	@Getter
	@Setter
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class MessageRow {
		private Long messageId;
		private Long sessionId;
		private String sender;
		private String content;
		private String metadata;
	}
}
