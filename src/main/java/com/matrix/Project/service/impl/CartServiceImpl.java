package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ConflictException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.CartMapper;
import com.matrix.Project.model.CartAddRequestDto;
import com.matrix.Project.model.CartDto;
import com.matrix.Project.model.entity.Cart;
import com.matrix.Project.model.entity.Customer;
import com.matrix.Project.repository.CartRepository;
import com.matrix.Project.repository.CustomerRepository;
import com.matrix.Project.service.CartService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final CartMapper cartMapper;
    private final CustomerRepository customerRepository;
    @Override
    public CartDto createCart(CartAddRequestDto dto) {
        log.info("Start createCart with dto: {}", dto);
        Customer customer = customerRepository.findById(dto.getCustomer_id())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + dto.getCustomer_id()));

        Optional<Cart> existingCartOpt = cartRepository.findByCustomerId(dto.getCustomer_id());

        if (existingCartOpt.isPresent()) {
            log.warn("Cart already exists for customer ID: {}", dto.getCustomer_id());
             throw new ConflictException("Cart already exists for this customer.");
        }

        Cart cart = cartMapper.toEntity(dto);
        cart.setCustomer(customer);
        Cart savedCart = cartRepository.save(cart);

        log.info("End createCart: New Cart created with ID {} for customer ID {}", savedCart.getId(), dto.getCustomer_id());
        return cartMapper.toDTO(savedCart);
    }

    @Override
    public CartDto getCartById(Integer id) {
        log.info("Start getCartById with ID: {}", id);
        Cart cart = cartRepository.findByIdWithItems(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        log.info("End getCartById with cart ID: {}", cart.getId());
        return cartMapper.toDTO(cart);
    }

    @Override
    public List<CartDto> getAllCarts() {
        log.info("End getAllCarts");
        return cartRepository.findAllWithItems()
                .stream()
                .map(cartMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteCart(Integer id) {
        log.info("Start deleteCart with ID: {}", id);
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found with ID" + id));
        if (cart.getCustomer() != null) {
            cart.getCustomer().setCart(null);
        }
        cartRepository.delete(cart);
        log.info("End deleteCart with ID: {}", id);
    }

}
