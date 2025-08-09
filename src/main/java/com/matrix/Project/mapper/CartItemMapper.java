package com.matrix.Project.mapper;

import com.matrix.Project.model.CartItemAddRequestDto;
import com.matrix.Project.model.CartItemDto;
import com.matrix.Project.model.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    @Mapping(source = "cart.id", target = "cartId")
    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    CartItemDto toDto(CartItem cartItem);

    CartItem toEntity(CartItemAddRequestDto dto);

    List<CartItemDto> toDtoList(List<CartItem> cartItems);
}
