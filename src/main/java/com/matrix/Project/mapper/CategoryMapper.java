package com.matrix.Project.mapper;

import com.matrix.Project.model.CategoryAddRequestDto;
import com.matrix.Project.model.CategoryDto;
import com.matrix.Project.model.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toDTO(Category category);
    Category toEntity(CategoryAddRequestDto dto);
    void updateEntityFromDto(CategoryAddRequestDto dto,@MappingTarget Category category);

}
