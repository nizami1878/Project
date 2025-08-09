package com.matrix.Project.controller;

import com.matrix.Project.model.SubCategoryAddRequestDto;
import com.matrix.Project.model.SubCategoryDto;
import com.matrix.Project.service.SubCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/subcategories")
public class SubCategoryController {
    private final SubCategoryService subCategoryService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
      public SubCategoryDto createSubCategory(@Valid @RequestBody SubCategoryAddRequestDto dto) {
        return subCategoryService.createSubCategory(dto);
    }

    @GetMapping("/{id}")
    public SubCategoryDto getSubCategoryById(@PathVariable Integer id) {
        return subCategoryService.getSubCategoryById(id);
    }

    @GetMapping
    public List<SubCategoryDto> getAllSubCategories() {
        return subCategoryService.getAllSubCategories();
    }
    @PutMapping("/{id}")
    public SubCategoryDto updateSubCategory(@PathVariable Integer id,  @Valid @RequestBody SubCategoryAddRequestDto dto) {
        return subCategoryService.updateSubCategory(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubCategory(@PathVariable Integer id) {
        subCategoryService.deleteSubCategory(id);
    }
}
