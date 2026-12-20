package com.pillog.backend.nutrient.mapper;

import java.util.ArrayList;
import org.apache.ibatis.annotations.Mapper;
import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.model.SearchDto;

@Mapper
public interface ProductMapper {
	
	public ArrayList<ProductCard> selectProductList(SearchDto searchDto); 
	
}
