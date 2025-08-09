package com.matrix.Project.mapper;

import com.matrix.Project.model.CustomerAddRequestDto;
import com.matrix.Project.model.CustomerDto;
import com.matrix.Project.model.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(target = "cart_id",source = "cart.id")
    @Mapping(target = "username",source = "username")
    CustomerDto toDTO(Customer customer);
    Customer toEntity(CustomerAddRequestDto dto);
}
