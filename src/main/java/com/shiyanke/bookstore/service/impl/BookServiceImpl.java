package com.shiyanke.bookstore.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.shiyanke.bookstore.entity.Book;
import com.shiyanke.bookstore.exception.InsufficientStockException;
import com.shiyanke.bookstore.mapper.BookMapper;
import com.shiyanke.bookstore.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deductStock(Long bookId, Integer quantity) {
        Book book = this.getById(bookId);
        if (book == null) throw new RuntimeException("图书不存在");

        // 核心业务校验：双库存逻辑
        if (book.getTotalStock() < quantity) {
            throw new InsufficientStockException("库存不足，当前库存: " + book.getTotalStock());
        }

        // 扣减总库存和可租库存
        book.setTotalStock(book.getTotalStock() - quantity);
        book.setRentableStock(book.getRentableStock() - quantity);

        if (!this.updateById(book)) {
            throw new RuntimeException("库存扣减失败，请重试");
        }
        return true;
    }

    // ... existing code ...
    @Override
    @Transactional
    public boolean inboundStock(Long bookId, Integer quantity) {
        Book book = this.getById(bookId);
        if (book == null) return false;

        int currentTotal = book.getTotalStock() != null ? book.getTotalStock() : 0;
        int currentRentable = book.getRentableStock() != null ? book.getRentableStock() : 0;

        book.setTotalStock(currentTotal + quantity);
        book.setRentableStock(currentRentable + quantity);

        return this.updateById(book);
    }
// ... existing code ...


    @Override
    public List<Book> getLowStockAlertList() {
        QueryWrapper<Book> wrapper = new QueryWrapper<>();
        wrapper.lt("total_stock", 10);
        return this.list(wrapper);
    }
}