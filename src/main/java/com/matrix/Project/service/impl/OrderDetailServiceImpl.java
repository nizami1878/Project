package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.OrderDetailMapper;
import com.matrix.Project.model.OrderDetailAddRequestDto;
import com.matrix.Project.model.OrderDetailDto;
import com.matrix.Project.model.entity.Order;
import com.matrix.Project.model.entity.OrderDetail;
import com.matrix.Project.model.entity.Product;
import com.matrix.Project.repository.OrderDetailRepository;
import com.matrix.Project.repository.OrderRepository;
import com.matrix.Project.repository.ProductRepository;
import com.matrix.Project.service.OrderDetailService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderDetailServiceImpl  implements OrderDetailService {
    private final OrderDetailRepository orderDetailRepository;
    private final OrderDetailMapper orderDetailMapper;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderDetailDto getOrderDetailById(Integer id) {
        log.info("Fetching order detail with ID: {}", id);
        OrderDetail detail = orderDetailRepository.findByIdWithOrderAndProduct(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order detail not found with ID: " + id));
        log.info("Order detail retrieved for ID: {}", id);
        return orderDetailMapper.toDTO(detail);
    }

    @Override
    public List<OrderDetailDto> getAllOrderDetails() {
        log.info("Total order details fetched");
        return orderDetailRepository.findAllWithOrderAndProduct()
                .stream()
                .map(orderDetailMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public OrderDetailDto updateOrderDetail(Integer id, OrderDetailAddRequestDto dto) {
        log.info("Updating order detail with ID: {}", id);
        OrderDetail orderDetail = orderDetailRepository.findByIdWithOrder(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderDetail not found with ID: " + id));

        Product product = productRepository.findById(dto.getProduct_id())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProduct_id()));

        orderDetail.setProduct(product);
        orderDetail.setQuantity(dto.getQuantity());

        BigDecimal sumPrice = BigDecimal.valueOf(product.getPrice()).multiply(BigDecimal.valueOf(dto.getQuantity()));
        orderDetail.setSumPrice(sumPrice);
        OrderDetail updatedDetail = orderDetailRepository.save(orderDetail);

        Order order = updatedDetail.getOrder();
        BigDecimal totalAmount = order.getOrderDetails().stream()
                .map(OrderDetail::getSumPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(totalAmount);
        orderRepository.save(order);
        log.info("Order detail updated with ID: {}", id);
        return orderDetailMapper.toDTO(updatedDetail);
    }}
