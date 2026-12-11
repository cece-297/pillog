package com.pillog.backend.nutrient.model;

public class Product {
	private int productId, brandId, shapeId, frequency, viewCnt, price;
	private String productName, portion, instruction, caution, ingredient, image;
	
	public Product() {
	}
	
	
	
	public Product(int productId, int brandId, int shapeId, int frequency, int viewCnt, int price, String productName,
			String portion, String instruction, String caution, String ingredient, String image) {
		super();
		this.productId = productId;
		this.brandId = brandId;
		this.shapeId = shapeId;
		this.frequency = frequency;
		this.viewCnt = viewCnt;
		this.price = price;
		this.productName = productName;
		this.portion = portion;
		this.instruction = instruction;
		this.caution = caution;
		this.ingredient = ingredient;
		this.image = image;
	}


	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getBrandId() {
		return brandId;
	}
	public void setBrandId(int brandId) {
		this.brandId = brandId;
	}
	public int getShapeId() {
		return shapeId;
	}
	public void setShapeId(int shapeId) {
		this.shapeId = shapeId;
	}
	public int getFrequency() {
		return frequency;
	}
	public void setFrequency(int frequency) {
		this.frequency = frequency;
	}
	public int getViewCnt() {
		return viewCnt;
	}
	public void setViewCnt(int viewCnt) {
		this.viewCnt = viewCnt;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getPortion() {
		return portion;
	}
	public void setPortion(String portion) {
		this.portion = portion;
	}
	public String getInstruction() {
		return instruction;
	}
	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}
	public String getCaution() {
		return caution;
	}
	public void setCaution(String caution) {
		this.caution = caution;
	}
	public String getIngredient() {
		return ingredient;
	}
	public void setIngredient(String ingredient) {
		this.ingredient = ingredient;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	
	
	
	
}
