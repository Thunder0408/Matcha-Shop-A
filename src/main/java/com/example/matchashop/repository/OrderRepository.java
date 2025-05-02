package com.example.matchashop.repository;

import com.example.matchashop.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository สำหรับจัดการกับข้อมูลคำสั่งซื้อ
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    /**
     * ค้นหาคำสั่งซื้อตามอีเมลลูกค้า
     */
    List<Order> findByCustomerEmail(String email);
    
    /**
     * ค้นหาคำสั่งซื้อในช่วงเวลาที่กำหนด
     */
    List<Order> findByOrderDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * ค้นหาคำสั่งซื้อตามสถานะ
     */
    List<Order> findByStatus(String status);
}