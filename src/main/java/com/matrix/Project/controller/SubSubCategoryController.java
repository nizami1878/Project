package com.matrix.Project.controller;

import com.matrix.Project.model.SubSubCategoryAddRequestDto;
import com.matrix.Project.model.SubSubCategoryDto;
import com.matrix.Project.service.SubSubCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/subsubcategories")
public class SubSubCategoryController {
    private final SubSubCategoryService subSubCategoryService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SubSubCategoryDto createSubSubCategory(@Valid @RequestBody SubSubCategoryAddRequestDto dto) {
        return subSubCategoryService.createSubSubCategory(dto);
    }

    @GetMapping("/{id}")
    public SubSubCategoryDto getSubSubCategoryById(@PathVariable Integer id) {
        return subSubCategoryService.getSubSubCategoryById(id);
    }

    @GetMapping
    public List<SubSubCategoryDto> getAllSubSubCategories() {
        return subSubCategoryService.getAllSubSubCategories();
    }
    @PutMapping("/{id}")
    public SubSubCategoryDto updateSubSubCategory(@PathVariable Integer id, @Valid @RequestBody SubSubCategoryAddRequestDto dto) {
        return subSubCategoryService.updateSubSubCategory(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubSubCategory(@PathVariable Integer id) {
        subSubCategoryService.deleteSubSubCategory(id);
    }
}
