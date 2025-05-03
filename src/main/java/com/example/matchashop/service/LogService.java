package com.example.matchashop.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Service
public class LogService {
    private final List<String> logs = new LinkedList<>();

    public void addLog(String log) {
        logs.add(LocalDateTime.now() + " - " + log);
        if (logs.size() > 100) {
            logs.remove(0); // เก็บล่าสุดแค่ 100 รายการ
        }
    }

    public List<String> getLogs() {
        return logs;
    }
}
