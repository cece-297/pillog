package com.pillog.backend.nutrient.controller;


import java.sql.SQLException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.SearchDto;
import com.pillog.backend.nutrient.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	private final ProductService service;
	
	public ProductController(ProductService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Product> getList(@ModelAttribute SearchDto searchDto) {
		return service.getList(searchDto);
	}
	

}
