package com.shiyanke.bookstore.controller;


import com.shiyanke.bookstore.commen.Result;
import com.shiyanke.bookstore.dto.SaleDTO;
import com.shiyanke.bookstore.service.SaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/sales")
@Tag(name = "销售结算模块", description = "处理前台收银与订单生成")
public class SaleController {

    @Resource
    private SaleService saleService;

    @PostMapping("/checkout")
    @Operation(summary = "销售结算", description = "生成订单并扣减库存")
    public Result<String> checkout(@RequestBody SaleDTO saleDTO) {
        String orderId = saleService.processSale(saleDTO);
        return Result.success(orderId);
    }
}