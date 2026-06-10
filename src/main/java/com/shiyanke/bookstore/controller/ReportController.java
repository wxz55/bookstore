package com.shiyanke.bookstore.controller;


import com.shiyanke.bookstore.commen.Result;
import com.shiyanke.bookstore.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/reports")
@Tag(name = "报表统计模块", description = "提供店长查看的经营数据")
public class ReportController {

    @Resource
    private ReportService reportService;

    @GetMapping("/daily")
    @Operation(summary = "获取今日销售报表")
    public Result<?> dailyReport() {
        return Result.success(reportService.getDailyReport());
    }
}