package com.matrix.Project.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderDetailDto {
    private Integer id;
    private Integer order_id;
    private Integer product_id;
    private int quantity;
    private BigDecimal SumPrice;
}
