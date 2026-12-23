package com.pillog.backend.nutrient.controller;


import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.ProductCard;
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
	public List<ProductCard> searchProduct(@ModelAttribute SearchDto searchDto,
			@AuthenticationPrincipal Integer memberId) {
		return service.searchProduct(searchDto, memberId);
	}
	
	@GetMapping("/{productId}")
	public Product getProductDetail(@PathVariable("productId") int productId,
			@AuthenticationPrincipal Integer memberId) {
		return service.getProductDetail(productId, memberId);
	}
	
	
	

}
