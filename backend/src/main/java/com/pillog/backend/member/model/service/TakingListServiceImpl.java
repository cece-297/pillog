package com.pillog.backend.member.model.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pillog.backend.member.exception.BusinessException;
import com.pillog.backend.member.model.dao.TakingListDao;
import com.pillog.backend.member.model.dto.TakingListDto;
import com.pillog.backend.nutrient.mapper.ProductMapper;
import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TakingListServiceImpl implements TakingListService {
	
	private final TakingListDao takingListDao;
	private final ProductMapper productMapper;
	private final ProductService productService;
	
	@Override
	@Transactional
	public TakingListDto.ItemResponse addTakingItem(Integer memberId, Integer productId, Boolean isTaking) {
		if (takingListDao.countProductById(productId) == 0) {
			throw new BusinessException(HttpStatus.NOT_FOUND, "PRODUCT_NOT_FOUND", "존재하지 않는 제품입니다.");
		}
		
		if (takingListDao.countTakingItem(memberId, productId) > 0) {
			throw new BusinessException(HttpStatus.CONFLICT, "ALREADY_REGISTERED_PRODUCT", "이미 복용 목록에 등록된 제품입니다.");
		}
		
		boolean taking = (isTaking == null) || isTaking;
		try {
			takingListDao.insertTakingItem(memberId, productId, taking);
		} catch (DuplicateKeyException e) {
			throw new BusinessException(HttpStatus.CONFLICT, "ALREADY_REGISTERED_PRODUCT", "이미 복용 목록에 등록된 제품입니다.");
		}
		
		return takingListDao.findTakingItem(memberId, productId);
	}
	
	@Override
	@Transactional(readOnly = true)
	public TakingListDto.ListResponse getTakingList(Integer memberId) {
		List<ProductCard> takingProducts = new ArrayList<>();
		List<ProductCard> stoppedProducts = new ArrayList<>();
		
		for (ProductCard product : productMapper.selectMyProductList(memberId)) {
			if (product.getIsTaking()) takingProducts.add(product);
			else stoppedProducts.add(product);
		}
		
		productService.setCautions(memberId, takingProducts); //주의는 복용 중인 제품만
		
		return new TakingListDto.ListResponse(takingProducts, stoppedProducts);
	}
	
	@Override
	@Transactional
	public TakingListDto.ItemResponse updateTakingStatus(Integer memberId, Integer productId, Boolean isTaking) {
		int updatedRows = takingListDao.updateTakingStatus(memberId, productId, isTaking);
		if (updatedRows == 0) {
			throw new BusinessException(HttpStatus.NOT_FOUND, "TAKING_ITEM_NOT_FOUND", "복용 목록에 존재하지 않는 제품입니다.");
		}
		return takingListDao.findTakingItem(memberId, productId);
	}
	
	@Override
	@Transactional
	public TakingListDto.DeleteResponse deleteTakingItem(Integer memberId, Integer productId) {
		int deletedRows = takingListDao.deleteTakingItem(memberId, productId);
		if (deletedRows == 0) {
			throw new BusinessException(HttpStatus.NOT_FOUND, "TAKING_ITEM_NOT_FOUND", "복용 목록에 존재하지 않는 제품입니다.");
		}
		return new TakingListDto.DeleteResponse("삭제 완료");
	}

}
