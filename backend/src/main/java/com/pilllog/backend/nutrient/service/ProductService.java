package com.pilllog.backend.nutrient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pilllog.backend.nutrient.dto.ProductDto;
import com.pilllog.backend.nutrient.mapper.ProductMapper;

@Service
public class ProductService {

	private final ProductMapper productMapper;

	public ProductService(ProductMapper productMapper) {
		this.productMapper = productMapper;
	}

	public List<ProductDto> getProducts() {
		return productMapper.findAll();
	}

	public ProductDto getProduct(int productId) {
		return productMapper.findById(productId);
	}
}
