package com.matrix.Project.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PasswordResetTokenAddRequestDto {
    @NotNull(message = "New Password cannot be null")
    private String newPassword;
}
