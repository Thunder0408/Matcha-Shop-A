package com.example.matchashop.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.matchashop.service.LogService;

import java.io.IOException;

@Component
public class RequestLoggingFilter implements Filter {

    @Autowired
    private LogService logService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String origin = httpRequest.getHeader("Origin");
        String method = httpRequest.getMethod();
        String endpoint = httpRequest.getRequestURI();

        if (origin != null && origin.contains("8080")) {
            String log = "เรียกจาก 8080 → " + method + " " + endpoint;
            System.out.println("[LOG] " + log);
            logService.addLog(log);
        }

        chain.doFilter(request, response);
    }
}
