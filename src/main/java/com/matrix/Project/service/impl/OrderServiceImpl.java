package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.BadRequestException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.OrderMapper;
import com.matrix.Project.model.OrderDto;
import com.matrix.Project.model.entity.*;
import com.matrix.Project.repository.*;
import com.matrix.Project.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderDetailRepository orderDetailRepository;
    @Override
    public OrderDto createOrder(Integer customerId) {
        log.info("Start creating order with ID {}", customerId);
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for customer"));

        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());
        if (cartItems.isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setCustomer(customer);

        List<OrderDetail> orderDetails = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem item : cartItems) {
            Product product = item.getProduct();
            int quantity = item.getQuantity();
            BigDecimal sumPrice = BigDecimal.valueOf(product.getPrice()).multiply(BigDecimal.valueOf(quantity));

            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setOrder(order);
            orderDetail.setProduct(product);
            orderDetail.setQuantity(quantity);
            orderDetail.setSumPrice(sumPrice);

            orderDetails.add(orderDetail);
            totalAmount = totalAmount.add(sumPrice);
        }

        order.setTotalAmount(totalAmount);
        order.setOrderDetails( orderDetails);

        Order savedOrder = orderRepository.save(order);
        orderDetailRepository.saveAll(orderDetails);

        cartItemRepository.deleteAll(cartItems);
        log.info("Order created for customer ID: {}", customerId);

        return orderMapper.toOrderDTO(savedOrder);
    }

    @Override
    public OrderDto getOrderById(Integer id) {
        log.info("Start get order by ID {}", id);
        Order order = orderRepository.findByIdWithOrderDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        log.info("Retrieved order with ID: {}", id);
        return orderMapper.toOrderDTO(order);
    }

    @Override
    public List<OrderDto> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAllWithDetails()
                .stream()
                .map(orderMapper::toOrderDTO)
                .collect(Collectors.toList());
    }
    @Override
    public void deleteOrder(Integer id) {
        log.info("Start deleting order by ID {}", id);
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        orderRepository.delete(order);
        log.info("Order deleted: {}", id);
    }
}
