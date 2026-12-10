package com.pilllog.backend.nutrient.dto;

// 프론트에서 복용 목록 추가/수정할 때 받는 값
public class TakingListRequest {

	private Integer productId;
	private Boolean isTaking;

	public Integer getProductId() { return productId; }
	public void setProductId(Integer productId) { this.productId = productId; }
	public Boolean getIsTaking() { return isTaking; }
	public void setIsTaking(Boolean isTaking) { this.isTaking = isTaking; }
}
