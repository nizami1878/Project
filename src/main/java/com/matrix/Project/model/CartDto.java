package com.matrix.Project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.List;

@Data
public class CartDto {
    private Integer id;
    private Integer customer_id;
    @JsonIgnore
    private List<CartItemDto> items;
}
