package com.pillog.backend.nutrient.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.ProductCard;
import com.pillog.backend.nutrient.service.WishListService;

@RestController
public class WishListController {
	private final WishListService service;
	
	public WishListController(WishListService service) {
		this.service = service;
	}
	
	@GetMapping("/members/me/wishlist")
	public List<ProductCard> getWishList(@AuthenticationPrincipal Integer memberId) {
		return service.getWishList(memberId);
	}
	
	@PostMapping("/api/products/{productId}/wishlist")
	public ResponseEntity<Void> addWish(@PathVariable("productId") Integer productId, @AuthenticationPrincipal Integer memberId) {
		service.addWish(memberId, productId);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
	@DeleteMapping("/api/products/{productId}/wishlist")
	public ResponseEntity<Void> deleteWish(@PathVariable("productId") Integer productId, @AuthenticationPrincipal Integer memberId) {
		service.deleteWish(memberId, productId);
		return ResponseEntity.ok().build();
	}
}
