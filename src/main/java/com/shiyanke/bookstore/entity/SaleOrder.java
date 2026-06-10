package com.shiyanke.bookstore.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sale_order")
public class SaleOrder {
    @TableId(type = IdType.ASSIGN_UUID)
    private String orderId;
    private Double totalAmount;
    private String paymentMethod;
    private LocalDateTime createTime;
}