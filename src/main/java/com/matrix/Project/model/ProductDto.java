package com.matrix.Project.model;

import lombok.Data;

@Data
public class ProductDto {
    private Integer id;
    private String name;
    private String description;
    private Integer subsubcategory_id;
    private Integer price;
}
