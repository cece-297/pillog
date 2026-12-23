package com.pillog.backend.nutrient.model;

import java.util.List;

public class Report {
	private Integer takingCnt, stoppedCnt;
	private List<NameCnt> functionTags, nutrients;
	private Integer dailyCost, monthlyCost;
	private List<ProductCard> takingProducts; //복용 중인 제품 목록
	
	public Integer getTakingCnt() {
		return takingCnt;
	}
	public void setTakingCnt(Integer takingCnt) {
		this.takingCnt = takingCnt;
	}
	public Integer getStoppedCnt() {
		return stoppedCnt;
	}
	public void setStoppedCnt(Integer stoppedCnt) {
		this.stoppedCnt = stoppedCnt;
	}
	public List<NameCnt> getFunctionTags() {
		return functionTags;
	}
	public void setFunctionTags(List<NameCnt> functionTags) {
		this.functionTags = functionTags;
	}
	public List<NameCnt> getNutrients() {
		return nutrients;
	}
	public void setNutrients(List<NameCnt> nutrients) {
		this.nutrients = nutrients;
	}
	public Integer getDailyCost() {
		return dailyCost;
	}
	public void setDailyCost(Integer dailyCost) {
		this.dailyCost = dailyCost;
	}
	public Integer getMonthlyCost() {
		return monthlyCost;
	}
	public void setMonthlyCost(Integer monthlyCost) {
		this.monthlyCost = monthlyCost;
	}
	public List<ProductCard> getTakingProducts() {
		return takingProducts;
	}
	public void setTakingProducts(List<ProductCard> takingProducts) {
		this.takingProducts = takingProducts;
	}
	
	
	
}
