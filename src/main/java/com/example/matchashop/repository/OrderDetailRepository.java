package com.example.matchashop.repository;

import com.example.matchashop.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository สำหรับจัดการกับข้อมูลรายละเอียดคำสั่งซื้อ
 */
@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    /**
     * ค้นหารายละเอียดคำสั่งซื้อตาม ID ของคำสั่งซื้อ
     */
    List<OrderDetail> findByOrderId(Long orderId);
    
    /**
     * ค้นหาสินค้าที่ถูกสั่งซื้อมากที่สุด เรียงลำดับตามจำนวนที่สั่ง
     */
    @Query("SELECT od.product.id, SUM(od.quantity) as total FROM OrderDetail od GROUP BY od.product.id ORDER BY total DESC")
    List<Object[]> findMostOrderedProducts();
}