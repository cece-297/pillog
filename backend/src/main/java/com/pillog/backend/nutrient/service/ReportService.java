package com.pillog.backend.nutrient.service;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.stereotype.Service;

import com.pillog.backend.nutrient.mapper.ProductMapper;
import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.model.ProductCaution;
import com.pillog.backend.nutrient.model.Report;

@Service
public class ReportService {
	private final ProductMapper mapper;
	
	ReportService(ProductMapper mapper) {
		this.mapper = mapper;
	}
	
	public Report getReport(Integer memberId) {
		if(memberId == null) return null;
		
		Report report = new Report();
		
		ArrayList<ProductCard> MyProducts = mapper.selectMyProductList(memberId);
		
		ArrayList<ProductCard> takingProducts = new ArrayList<>(); //복용 중인 제품만
		ArrayList<Integer> takingProductIds = new ArrayList<>();
		int stoppedCnt = 0;
		int dailyCost = 0;
		
		for(ProductCard product : MyProducts) {
			//복용 중단한 제품은 개수만 셈
			if(! product.getIsTaking()) {
				stoppedCnt++;
				continue;
			}
			
			takingProducts.add(product);
			takingProductIds.add(product.getProductId());
			
			//기능성 태그 스트링->배열로 쪼개어 세팅
			if(product.getFunctionTagsString() != null) product.setFunctionTags(product.getFunctionTagsString().split(","));
			
			//하루 비용 = 가격/n일분 (제품마다 반올림, 가격 없는 제품은 제외)
			if(product.getPrice() != null) {
				dailyCost += (int) Math.round(product.getPrice() / (double) product.getDays());
			}
		}
		
		//주의리스트 세팅 (id 목록이 비면 IN () 이 되어 sql 에러나므로 있을 때만)
		if(takingProductIds.size() != 0) {
			HashMap<Integer, ArrayList<ProductCaution>> cautionMap = new HashMap<>();
			
			for(ProductCaution caution : mapper.selectCautionList(memberId, takingProductIds)) {
				int productId = caution.getProductId();
				if(! cautionMap.containsKey(productId)) cautionMap.put(productId, new ArrayList<ProductCaution>());
				cautionMap.get(productId).add(caution);
			}
			
			for(ProductCard product : takingProducts) {
				product.setCautions(cautionMap.get(product.getProductId())); //주의 없으면 null 세팅
			}
		}
		
		report.setTakingCnt(takingProducts.size());
		report.setStoppedCnt(stoppedCnt);
		report.setDailyCost(dailyCost);
		report.setMonthlyCost(dailyCost * 30);
		report.setTakingProducts(takingProducts);
		
		report.setFunctionTags(mapper.selectFunctionTagCounts(memberId));
		report.setNutrients(mapper.selectNutrientCounts(memberId));
		
		return report;
	}
	

}
