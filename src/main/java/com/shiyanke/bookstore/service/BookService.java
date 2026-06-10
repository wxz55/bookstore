package com.shiyanke.bookstore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shiyanke.bookstore.entity.Book;

import java.util.List;

public interface BookService extends IService<Book> {
    boolean deductStock(Long bookId, Integer quantity);
    boolean inboundStock(Long bookId, Integer quantity);
    List<Book> getLowStockAlertList();
}