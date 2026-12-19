package com.pillog.backend.nutrient.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


public class ProductCard {
	private Integer productId, price, reviewCnt;
	private Double rating;
	private String image, brandName, productName, nutrients;
	@JsonIgnore private String functionTagsString; //기능성태그 ,로 나열
	private List<String> functionTags;

}
