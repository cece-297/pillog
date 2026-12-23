package com.pillog.backend.nutrient.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pillog.backend.nutrient.exception.ProductNotFound;
import com.pillog.backend.nutrient.exception.TooManyExcludes;
import com.pillog.backend.nutrient.mapper.ProductMapper;
import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.model.ProductCaution;
import com.pillog.backend.nutrient.model.SearchDto;

@Service
public class ProductService {
	private final ProductMapper mapper;
	
	public ProductService(ProductMapper mapper) {
		this.mapper = mapper;
	}
	
	public List<ProductCard> searchProduct(SearchDto searchDto, Integer memberId) { //@AuthenticationPrincipal
		//정규화
		searchDto.setKeyword(nomalizeKeyword(searchDto.getKeyword()));
		searchDto.setExcludes(nomalizeExcludes(searchDto.getExcludes()));
		searchDto.setFunctionTags(nomalizeCheckList(searchDto.getFunctionTags()));
		searchDto.setShapes(nomalizeCheckList(searchDto.getShapes()));
		
		//검증
		if( searchDto.getExcludes() != null && searchDto.getExcludes().size() > 10) {
			throw new TooManyExcludes("제외 검색어는 최대 10개까지 가능합니다. 제외어 개수=" + searchDto.getExcludes().size());
		}
		
		//Like이스케이프
		if(searchDto.getKeyword() != null) {
			searchDto.setKeyword(escapeLike(searchDto.getKeyword()));
		}
		
		if(searchDto.getExcludes() != null) {
		    List<String> excludes =	searchDto.getExcludes();
			for(int i=0; i<excludes.size(); i++) {
				excludes.set(i, escapeLike(excludes.get(i)));
			}
		}
		
		ArrayList<ProductCard> productList = mapper.selectProductList(searchDto);
		
		
		//기능성 태그 스트링->리스트로 쪼개어 세팅
		for(ProductCard product : productList) {
			if(product.getFunctionTagsString() != null) product.setFunctionTags(product.getFunctionTagsString().split(","));
		}
		
		//주의리스트 세팅
		if(memberId != null && productList.size() != 0) {
			ArrayList<Integer> productListIds = new ArrayList<>();
			for(ProductCard product : productList) productListIds.add(product.getProductId());
			
			//ProductCaution[productId=? cautionId=? ...] 
			//[PruductCaution] 리스트 생성 
			ArrayList<ProductCaution> cautionList = mapper.selectCautionList(memberId, productListIds);
			
			if(cautionList.size() != 0) {
				HashMap<Integer, ArrayList<ProductCaution>> cautionMap = new HashMap<>();
				
				//제품id:[ProductCaution]리스트 해쉬맵 생성
				for(ProductCaution caution : cautionList) {
					int productId = caution.getProductId();
					if(! cautionMap.containsKey(productId)) cautionMap.put(productId, new ArrayList<ProductCaution>());
					cautionMap.get(productId).add(caution);
				}
				
				//각 제품에 주의리스트 세팅
				for(ProductCard product : productList) {
					product.setCautions(cautionMap.get(product.getProductId())); //주의 없으면 null 세팅
				}
			}
		}
			
		return productList;
	}
	
	
	public Product getProductDetail(Integer productId, Integer memberId) {
		Product product = mapper.selectProductDetail(productId);
		if(product == null) throw new ProductNotFound("존재하지 않는 제품id입니다. productId = "+productId);
		
		//유효성분 리스트 세팅
		product.setNutrients(mapper.selectNutrientList(productId));
		
		//주의리스트 세팅
		if(memberId != null) {
			ArrayList<ProductCaution> cautionList = mapper.selectCautionList(memberId, new ArrayList<>(Arrays.asList(productId)));
			if(cautionList.size() !=0) product.setCautions(cautionList);
		}
		
		return product;
	}
	
	//제품 목록에 주의리스트 세팅 (복용 리포트, 마이페이지에서 사용)
	public void setCautions(Integer memberId, List<ProductCard> products) {
		if(memberId == null || products.size() == 0) return; //id 목록이 비면 IN () 이 되어 sql 에러남
		
		ArrayList<Integer> productIds = new ArrayList<>();
		for(ProductCard product : products) productIds.add(product.getProductId());
		
		HashMap<Integer, ArrayList<ProductCaution>> cautionMap = new HashMap<>();
		for(ProductCaution caution : mapper.selectCautionList(memberId, productIds)) {
			int productId = caution.getProductId();
			if(! cautionMap.containsKey(productId)) cautionMap.put(productId, new ArrayList<ProductCaution>());
			cautionMap.get(productId).add(caution);
		}
		
		for(ProductCard product : products) {
			product.setCautions(cautionMap.get(product.getProductId())); //주의 없으면 null 세팅
		}
	}
	
	private String nomalizeKeyword(String keyword) {
		if(keyword == null) {
			return null;
		}
		
		keyword = keyword.replaceAll("\\s+", "");
		if(keyword.equals("")) return null;
		return keyword;
	}
	
	private List<String> nomalizeExcludes(List<String> excludes) {
		if (excludes == null) return null;
		
		List<String> nlist = new ArrayList<>();
		for(String exclude : excludes) {
			if(exclude == null) continue; //null제거
			exclude = exclude.replaceAll("\\s+", "");
			
			if("".equals(exclude)) continue; //빈제외어 제거
			if(nlist.contains(exclude)) continue; //중복제외어 제거
			
			nlist.add(exclude);
		}
		
		//비면 null로 반환해야 sql 불필요한 조건문 작업 줄일 수 있음
		if(nlist.size() == 0) return null;
		
		return nlist;
	}
	
	private List<Integer> nomalizeCheckList(List<Integer> list) {
		if(list == null) return null;
		
		List<Integer> nlist = new ArrayList<>();
		for(Integer element : list) {
			if (element == null) continue;
			if (nlist.contains(element)) continue;
			nlist.add(element);
		}
		
		if(nlist.size() == 0) return null;
		
		return nlist;
	}
	
	//키워드 중 sql 와일드카드 등 있으면 일반 문자로 이스케이프
		// \ -> \\ 
		// % -> \% 
		// _ -> \_
	private String escapeLike(String s) {
		return s.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
	}
	

}
