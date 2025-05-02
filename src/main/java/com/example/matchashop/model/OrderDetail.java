package com.example.matchashop.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Entity class สำหรับเก็บข้อมูลรายละเอียดคำสั่งซื้อ
 */
@Entity
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore  // ป้องกันการเกิด infinite recursion เมื่อแปลงเป็น JSON
    private Order order;  // คำสั่งซื้อที่เกี่ยวข้อง

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;  // สินค้าที่สั่งซื้อ

    private Integer quantity;  // จำนวนที่สั่ง
    private BigDecimal price;  // ราคาต่อหน่วย ณ เวลาที่สั่ง

    // Constructors
    public OrderDetail() {
    }

    public OrderDetail(Product product, Integer quantity) {
        this.product = product;
        this.quantity = quantity;
        this.price = product.getPrice();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}