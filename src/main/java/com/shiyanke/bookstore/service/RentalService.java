package com.shiyanke.bookstore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shiyanke.bookstore.entity.RentalRecord;


public interface RentalService extends IService<RentalRecord> {
    /**
     * 借阅图书
     */
    void borrowBook(Long bookId, String memberCardNo);

    /**
     * 归还图书
     */
    void returnBook(Long recordId);
}