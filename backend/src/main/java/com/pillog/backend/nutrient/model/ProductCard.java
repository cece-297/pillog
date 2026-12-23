package com.pillog.backend.nutrient.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;


public class ProductCard {
	private Integer productId, price, reviewCnt;
	private Double rating;
	private String image, brandName, productName, nutrients;
	@JsonIgnore private String functionTagsString; //기능성태그,로 나열
	private String[] functionTags;
	private ArrayList<ProductCaution> cautions;
	@JsonFormat(pattern = "yyyy.MM.dd") private LocalDateTime startAt; //복용 시작일 (복용 리포트, 마이페이지에서 사용)
	@JsonFormat(pattern = "yyyy.MM.dd") private LocalDateTime endAt; //복용 중단일 (복용 중이면 null)
	private Integer days; //n일분 (복용 리포트 비용 계산용)
	private Boolean isTaking; //true: 복용 중, false: 복용 중단
	
	
	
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
	
	public LocalDateTime getStartAt() {
		return startAt;
	}
	public void setStartAt(LocalDateTime startAt) {
		this.startAt = startAt;
	}
	
	public LocalDateTime getEndAt() {
		return endAt;
	}
	public void setEndAt(LocalDateTime endAt) {
		this.endAt = endAt;
	}
	
	public Integer getDays() {
		return days;
	}
	public void setDays(Integer days) {
		this.days = days;
	}
	
	public Boolean getIsTaking() {
		return isTaking;
	}
	public void setIsTaking(Boolean isTaking) {
		this.isTaking = isTaking;
	}

}
