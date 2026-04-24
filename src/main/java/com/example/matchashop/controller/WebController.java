package com.example.matchashop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller สำหรับหน้าเว็บฝั่ง consumer (A)
 * ทำหน้าที่ serve หน้าเดียว (index.html)
 * หน้า index.html ใช้ fetch ใน JS เรียก API ของ B โดยตรง
 */
@Controller
public class WebController {

    @GetMapping("/")
    public String home() {
        return "index";
    }
}