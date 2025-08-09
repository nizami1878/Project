package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ConflictException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.CategoryMapper;
import com.matrix.Project.model.CategoryAddRequestDto;
import com.matrix.Project.model.CategoryDto;
import com.matrix.Project.model.entity.Category;
import com.matrix.Project.repository.CategoryRepository;
import com.matrix.Project.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryDto createCategory(CategoryAddRequestDto dto) {
        log.info("Start createCategory with name: {}", dto.getName());
        if (categoryRepository.existsByName(dto.getName())) {
            log.warn("Category already exists with name: {}", dto.getName());
            throw new ConflictException("Category with name '" + dto.getName() + "' already exists");
        }
        Category category = categoryMapper.toEntity(dto);
        log.info("End createCategory with ID: {}", category.getId());
        return categoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public CategoryDto getCategoryById(Integer id) {
        log.info("Start getCategoryById with ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        log.info("End getCategoryById with ID: {}", category.getId());
        return categoryMapper.toDTO(category);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        log.info("End getAllCategories with count");
        return categoryRepository.findAll().stream().map(categoryMapper::toDTO).collect(Collectors.toList());
    }
    @Override
    public CategoryDto updateCategory(Integer id, CategoryAddRequestDto dto) {
        log.info("Start updateCategory with ID: {}, dto: {}", id, dto);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        categoryMapper.updateEntityFromDto(dto, category);
        log.info("End updateCategory with ID: {}", category.getId());
        return categoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(Integer id) {
        log.info("Start deleteCategory with ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));

        categoryRepository.delete(category);
        log.info("End deleteCategory with ID: {}", id);
    }
}
