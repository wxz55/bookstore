package com.shiyanke.bookstore.controller;


import com.shiyanke.bookstore.commen.Result;
import com.shiyanke.bookstore.entity.Book;
import com.shiyanke.bookstore.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "图书与库存管理", description = "提供图书查询、入库及预警功能")
public class BookController {

    @Resource
    private BookService bookService;

    @GetMapping
    @Operation(summary = "获取图书列表")
    public Result<List<Book>> list() {
        return Result.success(bookService.list());
    }

    @GetMapping("/alert")
    @Operation(summary = "获取库存预警列表")
    public Result<List<Book>> alert() {
        return Result.success(bookService.getLowStockAlertList());
    }

    @PutMapping("/stock/in")
    @Operation(summary = "图书入库")
    public Result<String> inbound(@RequestParam Long bookId, @RequestParam Integer quantity) {
        boolean success = bookService.inboundStock(bookId, quantity);
        return success ? Result.success("入库成功") : Result.error("入库失败");
    }
}