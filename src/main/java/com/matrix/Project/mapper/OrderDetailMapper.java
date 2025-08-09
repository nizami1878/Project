package com.matrix.Project.mapper;

import com.matrix.Project.model.OrderDetailAddRequestDto;
import com.matrix.Project.model.OrderDetailDto;
import com.matrix.Project.model.entity.OrderDetail;
import com.matrix.Project.model.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OrderDetailMapper {
    void updateEntityFromDTO(OrderDetailAddRequestDto dto, @MappingTarget OrderDetail orderDetail);
    OrderDetail toEntity(OrderDetailAddRequestDto dto, Product product);
    @Mapping(target = "order_id",source = "order.id")
    @Mapping(target="product_id",source = "product.id")
    OrderDetailDto toDTO(OrderDetail orderDetail);
}
