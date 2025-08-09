package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ConflictException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.SubSubCategoryMapper;
import com.matrix.Project.model.SubSubCategoryAddRequestDto;
import com.matrix.Project.model.SubSubCategoryDto;
import com.matrix.Project.model.entity.SubCategory;
import com.matrix.Project.model.entity.SubSubCategory;
import com.matrix.Project.repository.SubCategoryRepository;
import com.matrix.Project.repository.SubSubCategoryRepository;
import com.matrix.Project.service.SubSubCategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubSubCategoryServiceImpl implements SubSubCategoryService {
    private final SubSubCategoryRepository subSubCategoryRepository;
    private final SubSubCategoryMapper subSubCategoryMapper;
    private final SubCategoryRepository subCategoryRepository;
    @Override
    public SubSubCategoryDto createSubSubCategory(SubSubCategoryAddRequestDto dto) {
        log.info("Start creating Subcategory: {}",dto.getName());
        if (subSubCategoryRepository.existsByName(dto.getName())) {
            log.warn("SubSubCategory name already exists: {}", dto.getName());
            throw new ConflictException("SubSubcategory with name '" + dto.getName() + "' already exists");
        }

        SubCategory subCategory = subCategoryRepository.findById(dto.getSubcategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with ID: " + dto.getSubcategoryId()));

        SubSubCategory subSubCategory = new SubSubCategory();
        subSubCategory.setName(dto.getName());
        subSubCategory.setSubcategory(subCategory);
        log.info("SubSubCategory created: {}", subSubCategory.getName());
        return subSubCategoryMapper.toDTO(subSubCategoryRepository.save(subSubCategory));}

    @Override
    public SubSubCategoryDto getSubSubCategoryById(Integer id) {
        log.info("Start getSubSubCategoryById: {}", id);
        SubSubCategory subSubCategory = subSubCategoryRepository.findByIdWithProducts(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubSubCategory not found with ID: " + id));
        log.info("Retrieved SubSubCategory with ID: {}", id);
        return subSubCategoryMapper.toDTO(subSubCategory);
    }

    @Override
    public List<SubSubCategoryDto> getAllSubSubCategories() {
        log.info("Fetching all SubSubCategories");
        return subSubCategoryRepository.findAll().stream().map(subSubCategoryMapper::toDTO).collect(Collectors.toList());
    }
    @Override
    public SubSubCategoryDto updateSubSubCategory(Integer id, SubSubCategoryAddRequestDto dto) {
        log.info("Start updating SubSubCategory: {}",dto.getName());
        SubSubCategory subSubCategory = subSubCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubSubCategory not found with ID: " + id));

        SubCategory subCategory = subCategoryRepository.findById(dto.getSubcategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with ID: " + dto.getSubcategoryId()));

        subSubCategory.setName(dto.getName());
        subSubCategory.setSubcategory(subCategory);
        log.info("SubSubCategory updated: {}", subSubCategory.getName());
        return subSubCategoryMapper.toDTO(subSubCategoryRepository.save(subSubCategory));
    }

    @Override
    public void deleteSubSubCategory(Integer id) {
        log.info("Start deleting SubSubCategory: {}",id);
        SubSubCategory subSubCategory = subSubCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));

        subSubCategoryRepository.delete(subSubCategory);
        log.info("SubSubCategory deleted: {}", id);
    }
}
