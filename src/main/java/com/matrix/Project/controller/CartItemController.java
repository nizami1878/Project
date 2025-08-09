package com.matrix.Project.controller;

import com.matrix.Project.model.CartItemAddRequestDto;
import com.matrix.Project.model.CartItemDto;
import com.matrix.Project.model.CartItemUpdateRequestDto;
import com.matrix.Project.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart_items")
public class CartItemController {
    private final CartItemService cartItemService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartItemDto createCartItem(@Valid @RequestBody CartItemAddRequestDto dto) {
        return cartItemService.createCartItem(dto);
    }

    @GetMapping("/cart/{cartId}")
    public List<CartItemDto> getCartItems(@PathVariable Integer cartId) {
        return cartItemService.getCartItemsByCartId(cartId);
    }

    @PutMapping("/{itemId}/quantity")
    public CartItemDto updateQuantity(@PathVariable Integer itemId, @Valid @RequestBody CartItemUpdateRequestDto requestDto) {
        return cartItemService.updateCartItem(itemId,requestDto);
    }

    @DeleteMapping("/{itemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable Integer itemId) {
        cartItemService.deleteCartItem(itemId);
    }
}
