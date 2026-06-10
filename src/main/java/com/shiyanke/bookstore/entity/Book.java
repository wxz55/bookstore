package com.shiyanke.bookstore.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("book")
@Schema(description = "图书实体")
public class Book {
    @TableId(type = IdType.AUTO)
    @Schema(description = "图书ID")
    private Long id;

    @Schema(description = "ISBN条形码")
    private String isbn;

    @Schema(description = "书名")
    private String title;

    @Schema(description = "作者")
    private String author;

    @Schema(description = "销售价格")
    private Double price;

    @Schema(description = "租赁价格(元/天)")
    private Double rentPrice;

    @Schema(description = "总库存")
    private Integer totalStock;

    @Schema(description = "可租库存")
    private Integer rentableStock;

    @Schema(description = "锁定库存(预订)")
    private Integer lockedStock;
}