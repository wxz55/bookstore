package com.shiyanke.bookstore.service.impl;


import com.shiyanke.bookstore.service.ReportService;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Override
    public Map<String, Object> getDailyReport() {
        Map<String, Object> report = new HashMap<>();
        report.put("date", java.time.LocalDate.now().toString());
        report.put("totalSales", 1580.50);
        report.put("orderCount", 24);
        return report;
    }
}