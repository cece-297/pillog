package com.pillog.backend.nutrient.model;

public class Nutrient {
	private Integer nutrientId;
	private String nutrientName, functionality, precaution;
	public Integer getNutrientId() {
		return nutrientId;
	}
	public void setNutrientId(Integer nutrientId) {
		this.nutrientId = nutrientId;
	}
	public String getNutrientName() {
		return nutrientName;
	}
	public void setNutrientName(String nutrientName) {
		this.nutrientName = nutrientName;
	}
	public String getFunctionality() {
		return functionality;
	}
	public void setFunctionality(String functionality) {
		this.functionality = functionality;
	}
	public String getPrecaution() {
		return precaution;
	}
	public void setPrecaution(String precaution) {
		this.precaution = precaution;
	}
	
	
}
