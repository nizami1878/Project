package com.matrix.Project.service;

import com.matrix.Project.model.SubSubCategoryAddRequestDto;
import com.matrix.Project.model.SubSubCategoryDto;

import java.util.List;

public interface SubSubCategoryService {
    SubSubCategoryDto createSubSubCategory(SubSubCategoryAddRequestDto dto);
    SubSubCategoryDto getSubSubCategoryById(Integer id);
    List<SubSubCategoryDto> getAllSubSubCategories();
    void deleteSubSubCategory(Integer id);
    SubSubCategoryDto updateSubSubCategory(Integer id, SubSubCategoryAddRequestDto dto);
}
