package com.matrix.Project.model;

import lombok.Data;

@Data
public class RenewPasswordRequestDto {
    private String oldPassword;
    private String newPassword;
}
