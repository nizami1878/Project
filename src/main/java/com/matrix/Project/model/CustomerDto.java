package com.matrix.Project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;


@Data
public class CustomerDto {
    private Integer id;
    @JsonIgnore
    private String password;
    private String email;
    private String username;
    @JsonIgnore
    private Integer cart_id;
}
