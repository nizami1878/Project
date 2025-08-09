package com.matrix.Project.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String description;
    private Integer price;
    @ManyToOne
    @JoinColumn(name = "subsubcategory_id", nullable = false)
    private SubSubCategory subSubCategory;
}
