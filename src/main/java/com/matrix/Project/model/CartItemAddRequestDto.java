package com.matrix.Project.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartItemAddRequestDto {
    @NotNull(message = "Cart ID must not be null")
    private Integer cartId;

    @NotNull(message = "Product ID must not be null")
    private Integer productId;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
}
