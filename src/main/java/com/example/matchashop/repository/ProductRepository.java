package com.example.matchashop.repository;

import com.example.matchashop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository สำหรับจัดการกับข้อมูลสินค้า
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    /**
     * ค้นหาสินค้าตามหมวดหมู่
     */
    List<Product> findByCategory(String category);
    
    /**
     * ค้นหาสินค้าที่มีชื่อคล้ายกับคำที่ระบุ (ไม่สนใจตัวพิมพ์ใหญ่-เล็ก)
     */
    List<Product> findByNameContainingIgnoreCase(String name);
    
    /**
     * ค้นหาสินค้าที่มีคะแนนความนิยมสูงสุด
     */
    @Query("SELECT p FROM Product p ORDER BY p.popularityScore DESC")
    List<Product> findTopByPopularityScore();
    
    /**
     * ค้นหาสินค้าที่มีราคาอยู่ในช่วงที่กำหนด
     */
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}