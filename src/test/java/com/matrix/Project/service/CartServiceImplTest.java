package com.matrix.Project.service;

import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.CartMapper;
import com.matrix.Project.model.CartAddRequestDto;
import com.matrix.Project.model.CartDto;
import com.matrix.Project.model.entity.Cart;
import com.matrix.Project.model.entity.Customer;
import com.matrix.Project.repository.CartRepository;
import com.matrix.Project.repository.CustomerRepository;
import com.matrix.Project.service.impl.CartServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartServiceImplTest {
    @Mock
    private CartRepository cartRepository;

    @Mock
    private CartMapper cartMapper;

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CartServiceImpl cartService;

    @Captor
    private ArgumentCaptor<Cart> cartCaptor;
    @Test
    void createCart_success() {
        CartAddRequestDto dto = new CartAddRequestDto();
        dto.setCustomer_id(1);

        Customer customer = new Customer();
        Cart cart = new Cart();
        Cart savedCart = new Cart();
        CartDto cartDto = new CartDto();

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(cartRepository.findByCustomerId(1)).thenReturn(Optional.empty());
        when(cartMapper.toEntity(dto)).thenReturn(cart);
        when(cartRepository.save(cart)).thenReturn(savedCart);
        when(cartMapper.toDTO(savedCart)).thenReturn(cartDto);

        CartDto result = cartService.createCart(dto);

        verify(cartRepository).save(cartCaptor.capture());
        assertEquals(customer, cartCaptor.getValue().getCustomer());
        assertEquals(cartDto, result);
    }

    @Test
    void createCart_customerNotFound_throwsException() {
        CartAddRequestDto dto = new CartAddRequestDto();
        dto.setCustomer_id(1);

        when(customerRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> cartService.createCart(dto));
    }

    @Test
    void getCartById_success() {
        Cart cart = new Cart();
        CartDto cartDto = new CartDto();

        when(cartRepository.findByIdWithItems(1)).thenReturn(Optional.of(cart));
        when(cartMapper.toDTO(cart)).thenReturn(cartDto);

        CartDto result = cartService.getCartById(1);

        assertEquals(cartDto, result);
    }

    @Test
    void getCartById_cartNotFound_throwsException() {
        when(cartRepository.findByIdWithItems(1)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> cartService.getCartById(1));
    }
    @Test
    void getAllCarts_success() {
        List<Cart> carts = List.of(new Cart(), new Cart());
        List<CartDto> cartDtos = List.of(new CartDto(), new CartDto());

        when(cartRepository.findAllWithItems()).thenReturn(carts);
        when(cartMapper.toDTO(any(Cart.class)))
                .thenReturn(cartDtos.get(0), cartDtos.get(1));

        List<CartDto> result = cartService.getAllCarts();
        assertEquals(cartDtos, result);
    }

    @Test
    void getAllCarts_emptyList() {
        when(cartRepository.findAllWithItems()).thenReturn(Collections.emptyList());
        List<CartDto> result = cartService.getAllCarts();
        assertTrue(result.isEmpty());
    }
    @Test
    void deleteCart_success() {
        Cart cart = new Cart();

        when(cartRepository.findById(1)).thenReturn(Optional.of(cart));

        cartService.deleteCart(1);

        verify(cartRepository).delete(cart);
    }

    @Test
    void deleteCart_cartNotFound_throwsException() {
        when(cartRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> cartService.deleteCart(1));
    }
}
