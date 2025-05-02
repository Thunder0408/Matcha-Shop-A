package com.example.matchashop.service;

import com.example.matchashop.model.Product;
import com.example.matchashop.repository.OrderDetailRepository;
import com.example.matchashop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class สำหรับจัดการกับบริการแนะนำสินค้า
 * ใช้รูปแบบที่ 3: การค้นหาข้อมูล
 */
@Service
public class RecommendationService {
    
    private final ProductRepository productRepository;
    private final OrderDetailRepository orderDetailRepository;
    
    public RecommendationService(ProductRepository productRepository,
                                 OrderDetailRepository orderDetailRepository) {
        this.productRepository = productRepository;
        this.orderDetailRepository = orderDetailRepository;
    }
    
    /**
     * ดึงข้อมูลสินค้าขายดี
     */
    public List<Product> getTopSellingProducts(int limit) {
        List<Object[]> mostOrderedProductIds = orderDetailRepository.findMostOrderedProducts();
        List<Long> topProductIds = mostOrderedProductIds.stream()
                .limit(limit)
                .map(result -> (Long) result[0])
                .collect(Collectors.toList());
        
        if (topProductIds.isEmpty()) {
            return productRepository.findTopByPopularityScore();
        }
        
        // ดึงรายละเอียดผลิตภัณฑ์ตาม ID และเรียงลำดับตามความนิยม
        List<Product> topProducts = new ArrayList<>();
        for (Long id : topProductIds) {
            productRepository.findById(id).ifPresent(topProducts::add);
        }
        
        return topProducts;
    }
    
    /**
     * ดึงข้อมูลสินค้าที่คล้ายกัน
     */
    public List<Product> getSimilarProducts(Long productId) {
        return productRepository.findById(productId).map(product -> {
            // ค้นหาสินค้าในหมวดหมู่เดียวกัน
            List<Product> sameCategory = productRepository.findByCategory(product.getCategory());
            
            // คัดกรองเพื่อไม่ให้รวมสินค้าเดิม
            return sameCategory.stream()
                    .filter(p -> !p.getId().equals(productId))
                    .collect(Collectors.toList());
        }).orElse(new ArrayList<>());
    }
    
    /**
     * แนะนำสินค้าสำหรับลูกค้า
     */
    public List<Product> getRecommendedProducts(String customerEmail) {
        // ในกรณีนี้เป็นการทำระบบแนะนำอย่างง่าย โดยเลือกสินค้าที่ได้รับความนิยมสูงสุด
        // สำหรับระบบที่ซับซ้อนกว่านี้ อาจมีการวิเคราะห์พฤติกรรมการซื้อและนำเสนอตามพฤติกรรมของลูกค้า
        return productRepository.findTopByPopularityScore();
    }
}