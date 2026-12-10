package com.pilllog.backend.nutrient.dto;

import java.time.LocalDateTime;

// takinglist 테이블 + product_name (JOIN 결과)
public class TakingListDto {

	private Integer memberId;
	private Integer productId;
	private String productName;
	private Boolean isTaking;
	private LocalDateTime startAt;

	public Integer getMemberId() { return memberId; }
	public void setMemberId(Integer memberId) { this.memberId = memberId; }
	public Integer getProductId() { return productId; }
	public void setProductId(Integer productId) { this.productId = productId; }
	public String getProductName() { return productName; }
	public void setProductName(String productName) { this.productName = productName; }
	public Boolean getIsTaking() { return isTaking; }
	public void setIsTaking(Boolean isTaking) { this.isTaking = isTaking; }
	public LocalDateTime getStartAt() { return startAt; }
	public void setStartAt(LocalDateTime startAt) { this.startAt = startAt; }
}
