package com.pillog.backend.nutrient.controller;


import java.sql.SQLException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.SearchDto;
import com.pillog.backend.nutrient.service.productService;

@RestController
@RequestMapping("/api/products")
public class productController {
	private final productService service;
	
	public productController(productService service) {
		this.service = service;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Product>> getList(@ModelAttribute SearchDto searchDto) throws SQLException {
		
	}
	

}
