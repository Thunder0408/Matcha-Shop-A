package com.example.matchashop.service;

import com.example.matchashop.model.Product;
import com.example.matchashop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service class สำหรับจัดการกับบริการเกี่ยวกับสินค้า
 * ใช้รูปแบบที่ 1: การเข้าถึงข้อมูลหรือ resource
 */
@Service
public class ProductService {
    
    private final ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    /**
     * ดึงข้อมูลสินค้าทั้งหมด
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    /**
     * ดึงข้อมูลสินค้าตาม ID
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    /**
     * ดึงข้อมูลสินค้าตามหมวดหมู่
     */
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    /**
     * สร้างสินค้าใหม่
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    
    /**
     * อัปเดตข้อมูลสินค้า
     */
    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return productRepository.findById(id).map(existingProduct -> {
            existingProduct.setName(productDetails.getName());
            existingProduct.setDescription(productDetails.getDescription());
            existingProduct.setPrice(productDetails.getPrice());
            existingProduct.setStockQuantity(productDetails.getStockQuantity());
            existingProduct.setCategory(productDetails.getCategory());
            existingProduct.setPopularityScore(productDetails.getPopularityScore());
            return productRepository.save(existingProduct);
        });
    }
    
    /**
     * ลบสินค้า
     */
    public boolean deleteProduct(Long id) {
        return productRepository.findById(id).map(product -> {
            productRepository.delete(product);
            return true;
        }).orElse(false);
    }
    
    /**
     * อัปเดตจำนวนสินค้าในสต็อก
     */
    public boolean updateStock(Long productId, int quantity) {
        return productRepository.findById(productId).map(product -> {
            int newStock = product.getStockQuantity() - quantity;
            if (newStock >= 0) {
                product.setStockQuantity(newStock);
                productRepository.save(product);
                return true;
            }
            return false;
        }).orElse(false);
    }
    
    /**
     * ค้นหาสินค้าตามชื่อ
     */
    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * ค้นหาสินค้าตามช่วงราคา
     */
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }
}