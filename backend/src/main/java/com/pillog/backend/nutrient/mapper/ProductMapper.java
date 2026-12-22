package com.pillog.backend.nutrient.mapper;

import java.util.ArrayList;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.pillog.backend.nutrient.model.Nutrient;
import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.model.ProductCaution;
import com.pillog.backend.nutrient.model.SearchDto;

@Mapper
public interface ProductMapper {
	
	public ArrayList<ProductCard> selectProductList(SearchDto searchDto);
	
	public ArrayList<ProductCaution> selectCautionList(@Param("memberId") Integer memberId, @Param("productListIds") ArrayList<Integer> productListIds);
	
	public Product selectProductDetail(@Param("productId") Integer productId);
	
	public ArrayList<Nutrient> selectNutrientList(@Param("productId") Integer productId);
	
	
}
