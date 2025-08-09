package com.matrix.Project.service;

import com.matrix.Project.model.OrderDetailAddRequestDto;
import com.matrix.Project.model.OrderDetailDto;

import java.util.List;

public interface OrderDetailService {
    OrderDetailDto getOrderDetailById(Integer id);
    List<OrderDetailDto> getAllOrderDetails();
    OrderDetailDto updateOrderDetail(Integer id, OrderDetailAddRequestDto dto);
}
