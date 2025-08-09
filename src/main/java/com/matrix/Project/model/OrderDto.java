package com.matrix.Project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data

public class OrderDto {
    private Integer id;
    private Integer customer_id;
    private LocalDateTime orderTime;
    private BigDecimal totalAmount;
    @JsonIgnore
    private List<OrderDetailDto> orderDetails;

}
