package com.example.matchashop.controller;

import com.example.matchashop.model.Product;
import com.example.matchashop.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller สำหรับจัดการ API endpoints เกี่ยวกับการแนะนำสินค้า
 */
@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    
    private final RecommendationService recommendationService;
    
    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }
    
    /**
     * ดึงข้อมูลสินค้าขายดี
     * GET /api/recommendations/top-selling?limit=5
     */
    @GetMapping("/top-selling")
    public ResponseEntity<List<Product>> getTopSellingProducts(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(recommendationService.getTopSellingProducts(limit));
    }
    
    /**
     * ดึงข้อมูลสินค้าที่คล้ายกัน
     * GET /api/recommendations/similar/{productId}
     */
    @GetMapping("/similar/{productId}")
    public ResponseEntity<List<Product>> getSimilarProducts(@PathVariable Long productId) {
        return ResponseEntity.ok(recommendationService.getSimilarProducts(productId));
    }
    
    /**
     * แนะนำสินค้าสำหรับลูกค้า
     * GET /api/recommendations/for-customer/{email}
     */
    @GetMapping("/for-customer/{email}")
    public ResponseEntity<List<Product>> getRecommendedProductsForCustomer(
            @PathVariable String email) {
        return ResponseEntity.ok(recommendationService.getRecommendedProducts(email));
    }
}