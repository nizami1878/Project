package com.matrix.Project.service;

import com.matrix.Project.model.CartItemAddRequestDto;
import com.matrix.Project.model.CartItemDto;
import com.matrix.Project.model.CartItemUpdateRequestDto;

import java.util.List;

public interface CartItemService {
    CartItemDto createCartItem(CartItemAddRequestDto dto);
    List<CartItemDto> getCartItemsByCartId(Integer cartId);
    void deleteCartItem(Integer cartItemId);
    CartItemDto updateCartItem(Integer cartItemId, CartItemUpdateRequestDto dto);
}
