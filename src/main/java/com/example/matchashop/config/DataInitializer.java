package com.example.matchashop.config;

import com.example.matchashop.model.Product;
import com.example.matchashop.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

/**
 * คลาสสำหรับเตรียมข้อมูลเริ่มต้นในฐานข้อมูล
 * ทำงานเมื่อแอปพลิเคชันเริ่มต้น
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        // ตรวจสอบว่ามีข้อมูลในฐานข้อมูลแล้วหรือไม่
        if (productRepository.count() == 0) {
            // เพิ่มข้อมูลสินค้ามัทฉะ
            Product[] products = {
                    new Product(
                            "Pure Matcha",
                            "มัทฉะ + น้ำ",
                            new BigDecimal("55.00"),
                            50,
                            "มัทฉะ",
                            90),
                    new Product(
                            "Matcha Latte",
                            "มัทฉะ + นม",
                            new BigDecimal("65.00"),
                            100,
                            "มัทฉะ, นม",
                            85),
                    new Product(
                            "Matcha Coconut Foam",
                            "มัทฉะ + นม + โฟมเนยถั่ว",
                            new BigDecimal("65.00"),
                            200,
                            "เครื่องดื่ม",
                            95),
                    new Product(
                            "Nutty Matcha",
                            "มัทฉะ + นม + โฟมเนยถั่ว",
                            new BigDecimal("75.00"),
                            80,
                            "เครื่องดื่ม",
                            100),
                    new Product(
                            "Salted Velvet Matcha",
                            "มัทฉะ + น้ำ + Sea Cream",
                            new BigDecimal("65.00"),
                            70,
                            "เครื่องดื่ม",
                            75),
                    new Product(
                            "Milk Fritters",
                            "นมสดทอดสูตรทางร้าน",
                            new BigDecimal("39.00"),
                            5,
                            "ขนมหวาน",
                            85),
            };

            productRepository.saveAll(Arrays.asList(products));

            System.out.println("เพิ่มข้อมูลสินค้าตัวอย่างเรียบร้อยแล้ว!");
        }
    }
}