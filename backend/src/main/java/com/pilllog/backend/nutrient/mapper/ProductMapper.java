package com.pilllog.backend.nutrient.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.pilllog.backend.nutrient.dto.ProductDto;

@Mapper
public interface ProductMapper {

	List<ProductDto> findAll();

	ProductDto findById(int productId);
}
