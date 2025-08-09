package com.matrix.Project.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class OrderAddRequestDto {
    @NotNull(message = "ID cannot be null")
    @Min(value = 1, message = "Customer_id must be greater than or equal to 1")
    private Integer customer_id;
    @NotNull(message = "Order time cannot be null")
    @PastOrPresent(message = "Order time must be in the past or present")
    private LocalDateTime orderTime;
    @NotNull(message = "totalAmount cannot be null")
    @Positive(message = "totalAmount must be a positive number")
    private BigDecimal totalAmount;
}
