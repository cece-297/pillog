package com.pilllog.backend.nutrient.dto;

// product 테이블 + brand_name, shape_name (JOIN 결과)
public class ProductDto {

	private Integer productId;
	private String productName;
	private Integer brandId;
	private String brandName;
	private Integer shapeId;
	private String shapeName;
	private String portion;
	private Integer frequency;
	private String instruction;
	private String caution;
	private String ingredient;
	private Integer viewCnt;
	private Integer price;
	private String image;

	public Integer getProductId() { return productId; }
	public void setProductId(Integer productId) { this.productId = productId; }
	public String getProductName() { return productName; }
	public void setProductName(String productName) { this.productName = productName; }
	public Integer getBrandId() { return brandId; }
	public void setBrandId(Integer brandId) { this.brandId = brandId; }
	public String getBrandName() { return brandName; }
	public void setBrandName(String brandName) { this.brandName = brandName; }
	public Integer getShapeId() { return shapeId; }
	public void setShapeId(Integer shapeId) { this.shapeId = shapeId; }
	public String getShapeName() { return shapeName; }
	public void setShapeName(String shapeName) { this.shapeName = shapeName; }
	public String getPortion() { return portion; }
	public void setPortion(String portion) { this.portion = portion; }
	public Integer getFrequency() { return frequency; }
	public void setFrequency(Integer frequency) { this.frequency = frequency; }
	public String getInstruction() { return instruction; }
	public void setInstruction(String instruction) { this.instruction = instruction; }
	public String getCaution() { return caution; }
	public void setCaution(String caution) { this.caution = caution; }
	public String getIngredient() { return ingredient; }
	public void setIngredient(String ingredient) { this.ingredient = ingredient; }
	public Integer getViewCnt() { return viewCnt; }
	public void setViewCnt(Integer viewCnt) { this.viewCnt = viewCnt; }
	public Integer getPrice() { return price; }
	public void setPrice(Integer price) { this.price = price; }
	public String getImage() { return image; }
	public void setImage(String image) { this.image = image; }
}
