package com.example.matchashop.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity class สำหรับเก็บข้อมูลคำสั่งซื้อ
 */
@Entity
@Table(name = "orders") // หลีกเลี่ยงการตั้งชื่อตารางที่ตรงกับคำสงวนของ SQL
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;      // ชื่อลูกค้า
    private String customerEmail;     // อีเมลลูกค้า
    private LocalDateTime orderDate;  // วันที่สั่งซื้อ
    private String status;            // สถานะคำสั่งซื้อ
    private BigDecimal totalAmount;   // ยอดรวมคำสั่งซื้อ

    // ความสัมพันธ์แบบ One-to-Many กับ OrderDetail
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderDetail> orderDetails = new ArrayList<>();

    // Constructors
    public Order() {
        this.orderDate = LocalDateTime.now();
        this.status = "PENDING";
    }

    public Order(String customerName, String customerEmail) {
        this();
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.totalAmount = BigDecimal.ZERO;
    }

    // Helper methods
    /**
     * เพิ่มรายการสินค้าในคำสั่งซื้อ
     */
    public void addOrderDetail(OrderDetail orderDetail) {
        orderDetails.add(orderDetail);
        orderDetail.setOrder(this);
        recalculateTotal();
    }

    /**
     * ลบรายการสินค้าในคำสั่งซื้อ
     */
    public void removeOrderDetail(OrderDetail orderDetail) {
        orderDetails.remove(orderDetail);
        orderDetail.setOrder(null);
        recalculateTotal();
    }

    /**
     * คำนวณยอดรวมของคำสั่งซื้อใหม่
     */
    public void recalculateTotal() {
        this.totalAmount = orderDetails.stream()
                .map(item -> item.getPrice().multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<OrderDetail> getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(List<OrderDetail> orderDetails) {
        this.orderDetails = orderDetails;
    }
}