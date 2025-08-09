package com.matrix.Project.service;

import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.OrderMapper;
import com.matrix.Project.model.OrderDto;
import com.matrix.Project.model.entity.*;
import com.matrix.Project.repository.*;
import com.matrix.Project.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

public class OrderServiceImplTest {
    @InjectMocks
    private OrderServiceImpl orderService;

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private CartRepository cartRepository;
    @Mock
    private CartItemRepository cartItemRepository;
    @Mock
    private OrderDetailRepository orderDetailRepository;
    @Mock
    private OrderMapper orderMapper;

    private Order order;
    private OrderDto orderDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        order = new Order();
        order.setId(1);
        orderDto = new OrderDto();
        orderDto.setId(1);
    }

    @Test
    void testGetOrderByIdSuccess() {
        when(orderRepository.findByIdWithOrderDetails(1)).thenReturn(Optional.of(order));
        when(orderMapper.toOrderDTO(order)).thenReturn(orderDto);

        OrderDto result = orderService.getOrderById(1);
        assertEquals(1, result.getId());
    }

    @Test
    void testGetOrderByIdNotFound() {
        when(orderRepository.findByIdWithOrderDetails(1)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> orderService.getOrderById(1));
    }
    @Test
    void testGetAllOrders_ShouldReturnList() {
        List<Order> mockOrders = List.of(new Order(), new Order());
        when(orderRepository.findAllWithDetails()).thenReturn(mockOrders);
        when(orderMapper.toOrderDTO(any(Order.class))).thenReturn(new OrderDto());

        List<OrderDto> result = orderService.getAllOrders();

        assertEquals(2, result.size());
        verify(orderRepository).findAllWithDetails();
    }
    @Test
    void testGetAllOrders_ShouldThrowException() {
        when(orderRepository.findAllWithDetails())
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(RuntimeException.class, () -> orderService.getAllOrders());
    }
    @Test
    void createOrder_success() {
        Integer customerId = 1;
        Customer customer = new Customer();
        customer.setId(customerId);

        Cart cart = new Cart();
        cart.setId(1);
        cart.setCustomer(customer);

        Product product = new Product();
        product.setId(1);
        product.setPrice(100);

        CartItem item = new CartItem();
        item.setId(1);
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(2);

        Order savedOrder = new Order();
        savedOrder.setId(1);
        savedOrder.setCustomer(customer);
        savedOrder.setOrderDate(LocalDateTime.now());
        savedOrder.setTotalAmount(BigDecimal.valueOf(200.0));

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(cartRepository.findByCustomerId(customerId)).thenReturn(Optional.of(cart));
        when(cartItemRepository.findByCartId(cart.getId())).thenReturn(List.of(item));
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);
        when(orderMapper.toOrderDTO(any(Order.class))).thenReturn(new OrderDto());

        OrderDto result = orderService.createOrder(customerId);

        assertNotNull(result);
        verify(orderRepository).save(any(Order.class));
        verify(orderDetailRepository).saveAll(anyList());
        verify(cartItemRepository).deleteAll(anyList());
    }

    @Test
    void createOrder_throwsCustomerNotFound() {
        Integer customerId = 1;
        when(customerRepository.findById(customerId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            orderService.createOrder(customerId);
        });

        verify(customerRepository).findById(customerId);
    }
    @Test
    void testDeleteOrder_Success() {
        Order order = new Order();
        order.setId(1);

        when(orderRepository.findById(1)).thenReturn(Optional.of(order));

        orderService.deleteOrder(1);

        verify(orderRepository).delete(order);
    }

    @Test
    void testDeleteOrder_NotFound() {
        when(orderRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> orderService.deleteOrder(1));
    }


}
