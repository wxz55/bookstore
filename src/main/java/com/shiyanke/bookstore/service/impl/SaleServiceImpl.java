package com.shiyanke.bookstore.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.shiyanke.bookstore.dto.SaleDTO;
import com.shiyanke.bookstore.entity.SaleOrder;
import com.shiyanke.bookstore.mapper.SaleOrderMapper;
import com.shiyanke.bookstore.service.BookService;
import com.shiyanke.bookstore.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class SaleServiceImpl extends ServiceImpl<SaleOrderMapper, SaleOrder> implements SaleService {

    @Autowired
    private BookService bookService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String processSale(SaleDTO saleDTO) {
        // 1. 模拟计算总价 (实际应遍历bookIds查询价格)
        Double totalPrice = 100.0; 

        // 2. 生成并保存订单
        SaleOrder order = new SaleOrder();
        order.setTotalAmount(totalPrice);
        order.setPaymentMethod(saleDTO.getPaymentMethod());
        order.setCreateTime(LocalDateTime.now());
        this.save(order);

        // 3. 核心步骤：遍历购物车扣减库存
        // 如果任何一本书库存不足，会抛出异常，触发整个事务回滚（订单也会被撤销）
        for (Long bookId : saleDTO.getBookIds()) {
            bookService.deductStock(bookId, 1); // 假设每种买1本
        }

        // 4. 模拟打印小票
        System.out.println("=== 小票打印成功 ===");
        System.out.println("订单号: " + order.getOrderId());
        System.out.println("总价: " + totalPrice);

        return order.getOrderId();
    }
}