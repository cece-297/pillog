package com.pilllog.backend.nutrient.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pilllog.backend.nutrient.dto.ProductDto;
import com.pilllog.backend.nutrient.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	// GET /api/products : 영양제 목록
	@GetMapping
	public List<ProductDto> getProducts() {
		return productService.getProducts();
	}

	// GET /api/products/{productId} : 영양제 상세
	@GetMapping("/{productId}")
	public ProductDto getProduct(@PathVariable int productId) {
		return productService.getProduct(productId);
	}
}
