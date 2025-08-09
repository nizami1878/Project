package com.matrix.Project.service;

import com.matrix.Project.model.RenewPasswordRequestDto;

public interface ForgotPasswordService {
    void sendResetToken(String email);
    void resetPassword(String token, String newPassword);
    void renewPassword(String email, RenewPasswordRequestDto request);

}
