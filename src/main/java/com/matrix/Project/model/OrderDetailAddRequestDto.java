package com.matrix.Project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderDetailAddRequestDto {
    @JsonIgnore
    private Integer order_id;
    @NotNull(message = "Product_id cannot be null")
    @Min(value = 1, message = "Product_id must be greater than or equal to 1")
    private Integer product_id;
    @NotNull(message = " Quantity cannot be null")
    @Positive(message = "Quantity must be a positive number")
    private int quantity;
    @JsonIgnore
    private BigDecimal SumPrice;

}
