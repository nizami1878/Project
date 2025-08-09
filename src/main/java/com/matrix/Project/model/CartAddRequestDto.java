package com.matrix.Project.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class CartAddRequestDto {
    @NotNull(message = "Customer_id cannot be null")
    @Min(value = 1, message = "Customer_id must be greater than or equal to 1")
    private Integer customer_id;

}
