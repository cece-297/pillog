package com.pillog.backend.nutrient.model;

public class ProductCaution {
	private Integer productId, cautionType;
	private String cautionName, cautionContent;
	
	
	
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
	}
	public Integer getCautionType() {
		return cautionType;
	}
	public void setCautionType(Integer cautionType) {
		this.cautionType = cautionType;
	}
	public String getCautionName() {
		return cautionName;
	}
	public void setCautionName(String cautionName) {
		this.cautionName = cautionName;
	}
	public String getCautionContent() {
		return cautionContent;
	}
	public void setCautionContent(String cautionContent) {
		this.cautionContent = cautionContent;
	}
	
	

}
