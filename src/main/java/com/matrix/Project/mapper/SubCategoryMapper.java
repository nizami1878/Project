package com.matrix.Project.mapper;

import com.matrix.Project.model.SubCategoryAddRequestDto;
import com.matrix.Project.model.SubCategoryDto;
import com.matrix.Project.model.entity.SubCategory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SubCategoryMapper {
    @Mapping(target = "categoryId",source = "category.id")
    SubCategoryDto toDTO(SubCategory subCategory);
    SubCategory toEntity(SubCategoryAddRequestDto dto);
    void updateEntityFromDTO(SubCategoryAddRequestDto dto,@MappingTarget SubCategory subCategory);
}
