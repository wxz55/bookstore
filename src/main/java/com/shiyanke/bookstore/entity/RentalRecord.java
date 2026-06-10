package com.shiyanke.bookstore.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;

@Data
@TableName("rental_record")
public class RentalRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long bookId;
    private String memberCardNo; // 会员卡号
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private Double fineAmount;   // 罚金
    private Integer status;      // 0: 借出中, 1: 已归还
}