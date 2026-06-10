package com.shiyanke.bookstore.service;

import java.util.Map;

public interface ReportService {
    /**
     * 获取今日销售报表
     */
    Map<String, Object> getDailyReport();
}