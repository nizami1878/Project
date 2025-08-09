package com.matrix.Project.service;

import com.matrix.Project.model.CartAddRequestDto;
import com.matrix.Project.model.CartDto;

import java.util.List;

public interface CartService {
    CartDto createCart(CartAddRequestDto dto);
    CartDto getCartById(Integer id);
    List<CartDto> getAllCarts();
    void deleteCart(Integer id);
}
