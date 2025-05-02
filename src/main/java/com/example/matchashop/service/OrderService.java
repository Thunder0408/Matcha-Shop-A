package com.example.matchashop.service;

import com.example.matchashop.model.Order;
import com.example.matchashop.model.OrderDetail;
import com.example.matchashop.model.Product;
import com.example.matchashop.repository.OrderDetailRepository;
import com.example.matchashop.repository.OrderRepository;
import com.example.matchashop.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class สำหรับจัดการกับบริการเกี่ยวกับคำสั่งซื้อ
 * ใช้รูปแบบที่ 2: การใช้ประโยชน์จากการเป็น tools หรือเครื่องมือในการทำ transaction
 */
@Service
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;
    
    public OrderService(OrderRepository orderRepository, 
                        OrderDetailRepository orderDetailRepository,
                        ProductRepository productRepository,
                        ProductService productService) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.productRepository = productRepository;
        this.productService = productService;
    }
    
    /**
     * ดึงข้อมูลคำสั่งซื้อทั้งหมด
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    /**
     * ดึงข้อมูลคำสั่งซื้อตาม ID
     */
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
    
    /**
     * ดึงข้อมูลคำสั่งซื้อตามอีเมลลูกค้า
     */
    public List<Order> getOrdersByCustomer(String email) {
        return orderRepository.findByCustomerEmail(email);
    }
    
    /**
     * ดึงข้อมูลคำสั่งซื้อตามช่วงเวลา
     */
    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findByOrderDateBetween(startDate, endDate);
    }
    
    /**
     * ดึงข้อมูลคำสั่งซื้อตามสถานะ
     */
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }
    
    /**
     * สร้างคำสั่งซื้อใหม่
     */
    @Transactional
    public Order createOrder(Order order) {
        // บันทึก Order ก่อน
        Order savedOrder = orderRepository.save(order);
        
        // ปรับปรุงสต็อก
        boolean allStockAvailable = true;
        for (OrderDetail detail : order.getOrderDetails()) {
            allStockAvailable = productService.updateStock(detail.getProduct().getId(), detail.getQuantity());
            if (!allStockAvailable) {
                throw new RuntimeException("สินค้า " + detail.getProduct().getName() + " มีไม่เพียงพอในสต็อก");
            }
        }
        
        // หลังจากตรวจสอบและปรับปรุงสต็อกทั้งหมด ให้คำนวณยอดรวม
        savedOrder.recalculateTotal();
        return orderRepository.save(savedOrder);
    }
    
    /**
     * อัปเดตสถานะคำสั่งซื้อ
     */
    @Transactional
    public Optional<Order> updateOrderStatus(Long id, String status) {
        return orderRepository.findById(id).map(order -> {
            order.setStatus(status);
            return orderRepository.save(order);
        });
    }
    
    /**
     * ยกเลิกคำสั่งซื้อ
     */
    @Transactional
    public boolean cancelOrder(Long id) {
        return orderRepository.findById(id).map(order -> {
            // ถ้าสถานะเป็น PENDING หรือ PROCESSING เท่านั้นที่สามารถยกเลิกได้
            if ("PENDING".equals(order.getStatus()) || "PROCESSING".equals(order.getStatus())) {
                order.setStatus("CANCELLED");
                
                // คืนสินค้ากลับเข้าสต็อก
                for (OrderDetail detail : order.getOrderDetails()) {
                    Product product = detail.getProduct();
                    product.setStockQuantity(product.getStockQuantity() + detail.getQuantity());
                    productRepository.save(product);
                }
                
                orderRepository.save(order);
                return true;
            }
            return false;
        }).orElse(false);
    }
    
    /**
     * ดึงข้อมูลสินค้าที่ถูกสั่งซื้อบ่อยที่สุด
     */
    public List<Object[]> getMostOrderedProducts() {
        return orderDetailRepository.findMostOrderedProducts();
    }
}