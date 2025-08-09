package com.matrix.Project.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "subsubcategories")
public class SubSubCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @ManyToOne
    @JoinColumn(name = "subcategory_id", nullable = false)
    private SubCategory subcategory;
    @OneToMany(mappedBy = "subSubCategory",cascade = CascadeType.ALL)
    private List<Product> products;
}
