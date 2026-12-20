package com.pillog.backend.nutrient.model;

import java.util.List;

public class SearchDto {
	private String keyword ;
	private List<String> excludes;
	private List<Integer> functionTags;
	private List<Integer> shapes;
	private Integer minPrice, maxPrice; //null 허용해야하므로 Integer씀
	private String sort;
	
	public String getKeyword() {
		return keyword;
	}
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}
	public List<String> getExcludes() {
		return excludes;
	}
	public void setExcludes(List<String> excludes) {
		this.excludes = excludes;
	}
	public List<Integer> getFunctionTags() {
		return functionTags;
	}
	public void setFunctionTags(List<Integer> functionTags) {
		this.functionTags = functionTags;
	}
	public List<Integer> getShapes() {
		return shapes;
	}
	public void setShapes(List<Integer> shapes) {
		this.shapes = shapes;
	}
	public Integer getMinPrice() {
		return minPrice;
	}
	public void setMinPrice(Integer minPrice) {
		this.minPrice = minPrice;
	}
	public Integer getMaxPrice() {
		return maxPrice;
	}
	public void setMaxPrice(Integer maxPrice) {
		this.maxPrice = maxPrice;
	}
	public String getSort() {
		return sort;
	}
	public void setSort(String sort) {
		this.sort = sort;
	}
	
}
