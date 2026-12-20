package com.pillog.backend.nutrient.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


public class ProductCard {
	private Integer productId, price, reviewCnt;
	private Double rating;
	private String image, brandName, productName, nutrients;
	@JsonIgnore private String functionTagsString; //기능성태그 ,로 나열
	private String[] functionTags;
	private ArrayList<ProductCaution> cautions;
	
	
	
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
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
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getNutrients() {
		return nutrients;
	}
	public void setNutrients(String nutrients) {
		this.nutrients = nutrients;
	}
	public String getFunctionTagsString() {
		return functionTagsString;
	}
	public void setFunctionTagsString(String functionTagsString) {
		this.functionTagsString = functionTagsString;
	}
	
	public String[] getFunctionTags() {
		return functionTags;
	}
	public void setFunctionTags(String[] functionTags) {
		this.functionTags = functionTags;
	}
	
	public ArrayList<ProductCaution> getCautions() {
		return cautions;
	}
	public void setCautions(ArrayList<ProductCaution> cautions) {
		this.cautions = cautions;
	}

}
