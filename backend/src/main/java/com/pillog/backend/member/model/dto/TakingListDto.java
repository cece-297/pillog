package com.pillog.backend.member.model.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class TakingListDto {
	
	@Getter
	@Setter
	@NoArgsConstructor
	public static class CreateRequest {
		private Boolean isTaking;
	}
	
	@Getter
	@Setter
	@NoArgsConstructor
	public static class UpdateRequest {
		@NotNull(message = "isTaking은 필수입니다.")
		private Boolean isTaking;
	}
	
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class ItemResponse {
		private Integer productId;
		private Boolean isTaking;
		private LocalDateTime startAt;
	}
	
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class ListItemResponse {
		private Integer productId;
		private String productName;
		private String brandName;
		private String image;
		private Boolean isTaking;
		private LocalDateTime startAt;
	}
	
	@Getter
	@AllArgsConstructor
	public static class DeleteResponse {
		private String message;
	}

}
