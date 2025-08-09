package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.CartItemMapper;
import com.matrix.Project.model.CartItemAddRequestDto;
import com.matrix.Project.model.CartItemDto;
import com.matrix.Project.model.CartItemUpdateRequestDto;
import com.matrix.Project.model.entity.Cart;
import com.matrix.Project.model.entity.CartItem;
import com.matrix.Project.model.entity.Product;
import com.matrix.Project.repository.CartItemRepository;
import com.matrix.Project.repository.CartRepository;
import com.matrix.Project.repository.ProductRepository;
import com.matrix.Project.service.CartItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemServiceImpl implements CartItemService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final CartItemMapper cartItemMapper;

    @Override
    public CartItemDto createCartItem(CartItemAddRequestDto dto) {
        log.info("Start createCartItem with dto: {}", dto);
        Cart cart = cartRepository.findById(dto.getCartId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with ID: " + dto.getCartId()));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProductId()));

        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setQuantity(dto.getQuantity());

        CartItem saved = cartItemRepository.save(cartItem);
        log.info("End createCartItem: CartItem created with ID {}", saved.getId());
        return cartItemMapper.toDto(saved);
    }

    @Override
    public List<CartItemDto> getCartItemsByCartId(Integer cartId) {
        log.info("Start getCartItemsByCartId with cartId: {}", cartId);
        if (!cartRepository.existsById(cartId)) {
            log.warn("Cart not found with ID: {}", cartId);
            throw new ResourceNotFoundException("Cart not found with ID: " + cartId);
        }
        List<CartItem> items = cartItemRepository.findByCartId(cartId);
        log.info("End getCartItemsByCartId with count: {}", items.size());
        return cartItemMapper.toDtoList(items);
    }

    @Override
    public void deleteCartItem(Integer cartItemId) {
        log.info("Start deleteCartItem with ID: {}", cartItemId);
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        cartItemRepository.delete(item);
        log.info("End deleteCartItem with ID: {}", cartItemId);
    }
    @Override
    public CartItemDto updateCartItem(Integer cartItemId, CartItemUpdateRequestDto dto) {
        log.info("Start updateCartItem with ID: {}, dto: {}", cartItemId, dto);
        CartItem item = cartItemRepository.findById(cartItemId)
            .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

    Product product = productRepository.findById(dto.getProductId())
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProductId()));

    item.setQuantity(dto.getQuantity());
    item.setProduct(product);
        log.info("End updateCartItem with ID: {}",cartItemId);
        return cartItemMapper.toDto(cartItemRepository.save(item));
}}
