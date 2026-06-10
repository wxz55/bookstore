package com.shiyanke.bookstore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shiyanke.bookstore.dto.SaleDTO;
import com.shiyanke.bookstore.entity.SaleOrder;


public interface SaleService extends IService<SaleOrder> {
    String processSale(SaleDTO saleDTO);
}