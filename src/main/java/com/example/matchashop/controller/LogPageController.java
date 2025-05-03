package com.example.matchashop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.matchashop.service.LogService;

@Controller
public class LogPageController {

    @Autowired
    private LogService logService;

    @GetMapping("/log")
    public String showLogPage(Model model) {
        model.addAttribute("logs", logService.getLogs());
        return "log"; // ชี้ไปที่ log.html ใน /templates/
    }
}
