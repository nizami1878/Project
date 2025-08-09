package com.matrix.Project.service;

import com.matrix.Project.model.SubCategoryAddRequestDto;
import com.matrix.Project.model.SubCategoryDto;

import java.util.List;

public interface SubCategoryService {
    SubCategoryDto createSubCategory(SubCategoryAddRequestDto dto);
    SubCategoryDto getSubCategoryById(Integer id);
    List<SubCategoryDto> getAllSubCategories();
    void deleteSubCategory(Integer id);
    SubCategoryDto updateSubCategory(Integer id, SubCategoryAddRequestDto dto);
}
