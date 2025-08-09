package com.matrix.Project.model;

import lombok.Data;

@Data
public class CartItemDto {
    private Integer id;
    private Integer cartId;
    private Integer productId;
    private String productName;
    private int quantity;
}
