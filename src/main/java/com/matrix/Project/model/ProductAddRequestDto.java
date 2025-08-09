package com.matrix.Project.model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductAddRequestDto {
    @NotNull(message = "Name cannot be null")
    @Size(min = 1, max = 100, message = "Name must be between 1 and 100 characters")
    private String name;
    @NotNull(message = "Description cannot be null")
    @Size(min = 1, max = 100, message = "Description must be between 1 and 100 characters")
    private String description;
    @NotNull(message = "SubSubCategoryId cannot be null")
    @Min(value = 1, message = "SubSubCategoryId must be greater than or equal to 1")
    private Integer subsubcategory_id;
    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be a positive number")
    @Digits(integer = 10, fraction = 2, message = "Price must have at most 10 integer digits and 2 decimal places")
    private Integer price;
}
