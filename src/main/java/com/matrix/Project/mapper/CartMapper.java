package com.matrix.Project.mapper;

import com.matrix.Project.model.CartAddRequestDto;
import com.matrix.Project.model.CartDto;
import com.matrix.Project.model.entity.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CartMapper {
    @Mapping(target = "customer_id",source = "customer.id")
    @Mapping(target = "items", source = "items")
    CartDto toDTO(Cart cart);
    Cart toEntity(CartAddRequestDto dto);
    void updateEntityFromDTO(CartAddRequestDto dto,@MappingTarget Cart cart);
}
