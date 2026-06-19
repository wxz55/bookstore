package com.shiyanke.bookstore.controller;


import com.shiyanke.bookstore.commen.Result;
import com.shiyanke.bookstore.entity.RentalRecord;
import com.shiyanke.bookstore.service.RentalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/rentals")
@Tag(name = "图书租赁模块", description = "处理图书借阅与归还")
public class RentalController {

    @Resource
    private RentalService rentalService;

    @GetMapping
    @Operation(summary = "获取租赁记录列表")
    public Result<List<RentalRecord>> list(@RequestParam(required = false) Integer status) {
        List<RentalRecord> records = status != null
                ? rentalService.lambdaQuery().eq(RentalRecord::getStatus, status).list()
                : rentalService.list();
        return Result.success(records);
    }

    @PostMapping("/borrow")
    @Operation(summary = "借阅图书")
    public Result<String> borrow(@RequestParam Long bookId, @RequestParam String memberCardNo) {
        rentalService.borrowBook(bookId, memberCardNo);
        return Result.success("借阅成功");
    }

    @PutMapping("/return/{id}")
    @Operation(summary = "归还图书")
    public Result<String> returnBook(@PathVariable Long id) {
        rentalService.returnBook(id);
        return Result.success("归还成功");
    }
}