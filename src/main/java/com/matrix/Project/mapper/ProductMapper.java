package com.matrix.Project.mapper;

import com.matrix.Project.model.ProductAddRequestDto;
import com.matrix.Project.model.ProductDto;
import com.matrix.Project.model.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "subsubcategory_id",source = "subSubCategory.id")
    ProductDto toProductDTO(Product product);
    Product toProduct(ProductAddRequestDto productAddRequestDto);
    void updateEntityFromDTO(ProductAddRequestDto dto,@MappingTarget Product product);
}
