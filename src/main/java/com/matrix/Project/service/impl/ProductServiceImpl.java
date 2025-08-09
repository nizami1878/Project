package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ConflictException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.ProductMapper;
import com.matrix.Project.model.ProductAddRequestDto;
import com.matrix.Project.model.ProductDto;
import com.matrix.Project.model.entity.Product;
import com.matrix.Project.model.entity.SubSubCategory;
import com.matrix.Project.repository.CartRepository;
import com.matrix.Project.repository.ProductRepository;
import com.matrix.Project.repository.SubSubCategoryRepository;
import com.matrix.Project.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CartRepository cartRepository;
    private final SubSubCategoryRepository subSubCategoryRepository;
    @Override
    public ProductDto createProduct(ProductAddRequestDto productAddRequestDto) {
        log.info("Create Product : {}", productAddRequestDto);
        if (productRepository.existsByName(productAddRequestDto.getName())) {
            log.warn("Product name already exists: {}", productAddRequestDto.getName());
            throw new ConflictException("Product with name '" + productAddRequestDto.getName() + "' already exists");
        }
        SubSubCategory subSubCategory = subSubCategoryRepository.findById(productAddRequestDto.getSubsubcategory_id())
                .orElseThrow(() -> new ResourceNotFoundException("SubSubCategory not found with ID: " + productAddRequestDto.getSubsubcategory_id()));
        Product product = productMapper.toProduct(productAddRequestDto);
        product.setSubSubCategory(subSubCategory);
        Product savedProduct = productRepository.save(product);
        log.info("Product created: {}",savedProduct.getName());
        return productMapper.toProductDTO(savedProduct);
    }

    @Override
    public ProductDto getProductById(Integer id) {
        log.info("Start getting Product by ID: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        log.info("Retrieved product with ID: {}", id);
        return productMapper.toProductDTO(product);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        log.info("Fetching all products");
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(productMapper::toProductDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto updateProduct(Integer id, ProductAddRequestDto dto) {
        log.info("Start updating Product with ID: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
        productMapper.updateEntityFromDTO(dto, product);
        log.info("Product updated: {}", product.getName());
        return productMapper.toProductDTO(productRepository.save(product));
    }

    @Override
    public void deleteProduct(Integer id) {
        log.info("Start deleting Product with ID: {}", id);
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        productRepository.delete(existingProduct);
        log.info("Product deleted: {}",existingProduct.getName());
    }

}
