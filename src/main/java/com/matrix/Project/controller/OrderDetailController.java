package com.matrix.Project.controller;

import com.matrix.Project.model.OrderDetailAddRequestDto;
import com.matrix.Project.model.OrderDetailDto;
import com.matrix.Project.service.OrderDetailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order-details")
public class OrderDetailController {
    private final OrderDetailService orderDetailService;
    @GetMapping("/{id}")
    public OrderDetailDto getOrderDetailById(@PathVariable Integer id) {
        return orderDetailService.getOrderDetailById(id);
    }

    @GetMapping
    public List<OrderDetailDto> getAllOrderDetails() {
        return orderDetailService.getAllOrderDetails();
    }

    @PutMapping("/{id}")
    public OrderDetailDto updateOrderDetail(@PathVariable Integer id,@Valid @RequestBody OrderDetailAddRequestDto dto) {
        return orderDetailService.updateOrderDetail(id, dto);
    }

}
