package com.pillog.backend.nutrient.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pillog.backend.nutrient.mapper.ProductMapper;
import com.pillog.backend.nutrient.model.Product;
import com.pillog.backend.nutrient.model.SearchDto;

@Service
public class ProductService {
	private final ProductMapper mapper;
	
	public ProductService(ProductMapper mapper) {
		this.mapper = mapper;
	}
	
	
	public List<Product> getList(SearchDto searchDto) {
		
		//정규화
		searchDto.setKeyword(nomalizeKeyword(searchDto.getKeyword()));
		searchDto.setExcludes(nomalizeExcludes(searchDto.getExcludes()));
		searchDto.setFunctionTags(nomalizeCheckList(searchDto.getFunctionTags()));
		searchDto.setShapes(nomalizeCheckList(searchDto.getShapes()));
		
		
		
		return mapper.selectList(searchDto);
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
			exclude = exclude.replaceAll("\\s+", "");
			
			if(exclude == null || "".equals(exclude)) continue; //null, 빈제외어 제거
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

}
