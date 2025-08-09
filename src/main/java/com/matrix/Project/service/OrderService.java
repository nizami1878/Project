package com.matrix.Project.service;

import com.matrix.Project.model.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(Integer customerId);
    OrderDto getOrderById(Integer id);
    List<OrderDto> getAllOrders();
    void deleteOrder(Integer id);
}
