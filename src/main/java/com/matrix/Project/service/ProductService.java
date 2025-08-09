package com.matrix.Project.service;

import com.matrix.Project.model.ProductAddRequestDto;
import com.matrix.Project.model.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto createProduct(ProductAddRequestDto productAddRequestDto);
    ProductDto getProductById(Integer id);
    List<ProductDto> getAllProducts();
    ProductDto updateProduct(Integer id, ProductAddRequestDto productAddRequestDto);
    void deleteProduct(Integer id);
}
