package com.matrix.Project.service;

import com.matrix.Project.model.CategoryAddRequestDto;
import com.matrix.Project.model.CategoryDto;

import java.util.List;
public interface CategoryService {
    CategoryDto createCategory(CategoryAddRequestDto dto);
    CategoryDto getCategoryById(Integer id);
    List<CategoryDto> getAllCategories();
    void deleteCategory(Integer id);
    CategoryDto updateCategory(Integer id, CategoryAddRequestDto dto);
}
