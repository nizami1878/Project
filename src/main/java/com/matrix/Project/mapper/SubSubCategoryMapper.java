package com.matrix.Project.mapper;

import com.matrix.Project.model.SubSubCategoryAddRequestDto;
import com.matrix.Project.model.SubSubCategoryDto;
import com.matrix.Project.model.entity.SubSubCategory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SubSubCategoryMapper {
    @Mapping(target ="subCategoryId",source = "subcategory.id")
    SubSubCategoryDto toDTO(SubSubCategory subSubCategory);
    SubSubCategory toEntity(SubSubCategoryAddRequestDto dto);
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(SubSubCategoryAddRequestDto dto, @MappingTarget SubSubCategory entity);
}
