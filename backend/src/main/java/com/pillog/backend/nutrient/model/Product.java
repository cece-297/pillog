package com.pillog.backend.nutrient.model;

import java.util.ArrayList;

public class Product {
	private Integer productId, frequency, days, price, reviewCnt;
	private Double rating;
	private String productName, brandName, shapeName, portion, instruction, precaution, ingredient, image;
	private ArrayList<ProductCaution> cautions;
	private ArrayList<Nutrient> nutrients;
	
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
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	public Integer getReviewCnt() {
		return reviewCnt;
	}
	public void setReviewCnt(Integer reviewCnt) {
		this.reviewCnt = reviewCnt;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getShapeName() {
		return shapeName;
	}
	public void setShapeName(String shapeName) {
		this.shapeName = shapeName;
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
	public String getPrecaution() {
		return precaution;
	}
	public void setPrecaution(String precaution) {
		this.precaution = precaution;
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
	
	public ArrayList<ProductCaution> getCautions() {
		return cautions;
	}
	public void setCautions(ArrayList<ProductCaution> cautions) {
		this.cautions = cautions;
	}
	public ArrayList<Nutrient> getNutrients() {
		return nutrients;
	}
	public void setNutrients(ArrayList<Nutrient> nutrients) {
		this.nutrients = nutrients;
	}
	public Integer getDays() {
		return days;
	}
	public void setDays(Integer days) {
		this.days = days;
	}
}
