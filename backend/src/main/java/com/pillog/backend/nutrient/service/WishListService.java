package com.pillog.backend.nutrient.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.pillog.backend.nutrient.exception.ProductNotFound;
import com.pillog.backend.nutrient.mapper.ProductMapper;
import com.pillog.backend.nutrient.model.ProductCard;

@Service
public class WishListService {
	private final ProductMapper mapper;
	private final ProductService productService;
	
	public WishListService(ProductMapper mapper, ProductService productService) {
		this.mapper = mapper;
		this.productService = productService;
	}
	
	public List<ProductCard> getWishList(Integer memberId) {
		List<ProductCard> wishList = mapper.selectWishList(memberId);
		
		//기능성 태그 스트링->배열로 쪼개어 세팅
		for(ProductCard product : wishList) {
			if(product.getFunctionTagsString() != null) product.setFunctionTags(product.getFunctionTagsString().split(","));
		}
		
		//주의리스트 세팅
		productService.setCautions(memberId, wishList);
		
		return wishList;
	}
	
	public void addWish(Integer memberId, Integer productId) {
		try {
			mapper.insertWish(memberId, productId);
		} catch (DataIntegrityViolationException e) {
			//외래키 위반
			throw new ProductNotFound("존재하지 않는 제품id입니다. productId = " + productId);
		}
	}
	
	public void deleteWish(Integer memberId, Integer productId) {
		mapper.deleteWish(memberId, productId);
	}
}
