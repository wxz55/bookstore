package com.shiyanke.bookstore.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.shiyanke.bookstore.entity.Book;
import com.shiyanke.bookstore.entity.RentalRecord;
import com.shiyanke.bookstore.mapper.RentalRecordMapper;
import com.shiyanke.bookstore.service.BookService;
import com.shiyanke.bookstore.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
public class RentalServiceImpl extends ServiceImpl<RentalRecordMapper, RentalRecord> implements RentalService {

    @Autowired
    private BookService bookService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void borrowBook(Long bookId, String memberCardNo) {
        Book book = bookService.getById(bookId);
        if (book == null || book.getRentableStock() <= 0) {
            throw new RuntimeException("该书已被借出或无库存");
        }
        book.setRentableStock(book.getRentableStock() - 1);
        bookService.updateById(book);

        RentalRecord record = new RentalRecord();
        record.setBookId(bookId);
        record.setMemberCardNo(memberCardNo);
        record.setBorrowDate(LocalDate.now());
        record.setStatus(0);
        this.save(record);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void returnBook(Long recordId) {
        RentalRecord record = this.getById(recordId);
        if (record == null || record.getStatus() == 1) {
            throw new RuntimeException("记录不存在或已归还");
        }
        
        long days = java.time.temporal.ChronoUnit.DAYS.between(record.getBorrowDate(), LocalDate.now());
        double fine = days > 7 ? (days - 7) * 1.0 : 0.0;

        record.setReturnDate(LocalDate.now());
        record.setFineAmount(fine);
        record.setStatus(1);
        this.updateById(record);

        Book book = bookService.getById(record.getBookId());
        book.setRentableStock(book.getRentableStock() + 1);
        bookService.updateById(book);
    }
}