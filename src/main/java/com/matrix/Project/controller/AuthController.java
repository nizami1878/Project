package com.matrix.Project.controller;

import com.matrix.Project.model.LoginRequestDto;
import com.matrix.Project.model.PasswordResetTokenAddRequestDto;
import com.matrix.Project.model.RenewPasswordRequestDto;
import com.matrix.Project.service.AuthService;
import com.matrix.Project.service.ForgotPasswordService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final ForgotPasswordService forgotPasswordService;
    private final AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequestDto loginRequest) {
        String token = authService.login(loginRequest.getUsername(), loginRequest.getPassword());
        return ResponseEntity.ok(Map.of("token", token));
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        authService.logout(request);
        return ResponseEntity.ok("User logged out successfully");
        }
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestParam String email) {
        forgotPasswordService.sendResetToken(email);
        return ResponseEntity.ok("Password reset email sent.");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword( @RequestParam("token") String token,
                                            @RequestBody PasswordResetTokenAddRequestDto request) {
        forgotPasswordService.resetPassword(token, request.getNewPassword());
        return ResponseEntity.ok("Password reset successful");
}
    @PostMapping("/renew-password")
    public ResponseEntity<String> renewPassword(
            @RequestBody RenewPasswordRequestDto request,
            @RequestParam String email
            ) {

        forgotPasswordService.renewPassword(email, request);
        return ResponseEntity.ok("Password updated successfully.");
    }
}
