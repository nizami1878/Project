package com.matrix.Project.controller;

import com.matrix.Project.model.CartAddRequestDto;
import com.matrix.Project.model.CartDto;
import com.matrix.Project.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/carts")
public class CartController {
    private final CartService cartService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartDto createCart( @Valid @RequestBody CartAddRequestDto dto) {
        return cartService.createCart(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartDto> getCart(@PathVariable Integer id) {
        return ResponseEntity.ok(cartService.getCartById(id));
    }

    @GetMapping
    public List<CartDto> getAllCarts() {
        return cartService.getAllCarts();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCart(@PathVariable Integer id) {
        cartService.deleteCart(id);
    }
}
