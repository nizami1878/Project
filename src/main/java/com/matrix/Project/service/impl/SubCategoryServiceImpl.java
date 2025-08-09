package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ConflictException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.SubCategoryMapper;
import com.matrix.Project.model.SubCategoryAddRequestDto;
import com.matrix.Project.model.SubCategoryDto;
import com.matrix.Project.model.entity.Category;
import com.matrix.Project.model.entity.SubCategory;
import com.matrix.Project.repository.CategoryRepository;
import com.matrix.Project.repository.SubCategoryRepository;
import com.matrix.Project.service.SubCategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubCategoryServiceImpl  implements SubCategoryService {
    private final SubCategoryRepository subCategoryRepository;
    private final SubCategoryMapper subCategoryMapper;
    private final CategoryRepository categoryRepository;
    @Override
    public SubCategoryDto createSubCategory(SubCategoryAddRequestDto dto) {
        log.info("Start creating Subcategory :{}",dto.getName());
        if (subCategoryRepository.existsByName(dto.getName())) {
            log.warn("SubCategory name already exists: {}", dto.getName());
            throw new ConflictException("Subcategory with name '" + dto.getName() + "' already exists");
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + dto.getCategoryId()));

        SubCategory subCategory = new SubCategory();
        subCategory.setName(dto.getName());
        subCategory.setCategory(category);
        log.info("SubCategory created: {}", subCategory.getName());
        return subCategoryMapper.toDTO(subCategoryRepository.save(subCategory));
    }


    @Override
    public SubCategoryDto getSubCategoryById(Integer id) {
        log.info("Start getting SubCategory by ID: {}", id);
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        log.info("Retrieved SubCategory with ID: {}", id);
        return subCategoryMapper.toDTO(subCategory);
    }

    @Override
    public List<SubCategoryDto> getAllSubCategories() {
        log.info("Fetching all SubCategories");
        return subCategoryRepository.findAll().stream().map(subCategoryMapper::toDTO).collect(Collectors.toList());
    }
    @Override
    public SubCategoryDto updateSubCategory(Integer id, SubCategoryAddRequestDto dto) {
        log.info("Start updating SubCategory with ID: {}", id);
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with ID: " + id));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + dto.getCategoryId()));

        subCategory.setName(dto.getName());
        subCategory.setCategory(category);
        log.info("SubCategory updated: {}",subCategory.getName());
        return subCategoryMapper.toDTO(subCategoryRepository.save(subCategory));
    }

    @Override
    public void deleteSubCategory(Integer id) {
        log.info("Start deleting SubCategory with ID: {}", id);
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));

        subCategoryRepository.delete(subCategory);
        log.info("Subcategory deleted: {}", id);
    }
}
