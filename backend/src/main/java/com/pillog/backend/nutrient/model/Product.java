package com.pillog.backend.nutrient.model;

public class Product {
	private Integer productId, frequency, viewCnt, price, reviewCnt;
	private Double rating;
	private String productName, brand, shape, portion, instruction, caution, ingredient, image, nutrients;
	
	public Product() {
	}
	
	
	public Product(int productId, String brand, String shape, Integer frequency, Integer viewCnt, Integer price, String productName,
			String portion, String instruction, String caution, String ingredient, String image) {
		super();
		this.productId = productId;
		this.brand = brand;
		this.shape = shape;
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


	public Integer getProductId() {
		return productId;
	}


	public void setProductId(Integer productId) {
		this.productId = productId;
	}


	public Integer getFrequency() {
		return frequency;
	}


	public void setFrequency(Integer frequency) {
		this.frequency = frequency;
	}


	public Integer getViewCnt() {
		return viewCnt;
	}


	public void setViewCnt(Integer viewCnt) {
		this.viewCnt = viewCnt;
	}


	public Integer getPrice() {
		return price;
	}


	public void setPrice(Integer price) {
		this.price = price;
	}


	public String getProductName() {
		return productName;
	}


	public void setProductName(String productName) {
		this.productName = productName;
	}


	public String getBrand() {
		return brand;
	}


	public void setBrand(String brand) {
		this.brand = brand;
	}


	public String getShape() {
		return shape;
	}


	public void setShape(String shape) {
		this.shape = shape;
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
