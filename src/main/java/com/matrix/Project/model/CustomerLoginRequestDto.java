package com.matrix.Project.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerLoginRequestDto {
    @Email
    private String email;

    @NotBlank
    private String password;
}
