package com.shiyanke.bookstore.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.List;

@Data
@Schema(description = "销售结算请求参数")
public class SaleDTO {
    @Schema(description = "图书ID列表")
    private List<Long> bookIds;

    @Schema(description = "支付方式")
    private String paymentMethod;
}