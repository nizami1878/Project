package com.matrix.Project.mapper;

import com.matrix.Project.model.OrderAddRequestDto;
import com.matrix.Project.model.OrderDto;
import com.matrix.Project.model.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(target = "customer_id",source = "customer.id")
    @Mapping(target = "orderTime", source = "orderDate")
    OrderDto toOrderDTO(Order order);
    Order toOrder(OrderAddRequestDto orderAddRequestDto);
    void updateEntityFromDTO(OrderAddRequestDto dto,@MappingTarget Order order);
}
