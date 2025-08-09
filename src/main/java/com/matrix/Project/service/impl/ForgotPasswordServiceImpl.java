package com.matrix.Project.service.impl;

import com.matrix.Project.model.RenewPasswordRequestDto;
import com.matrix.Project.model.entity.Customer;
import com.matrix.Project.model.entity.PasswordResetToken;
import com.matrix.Project.repository.CustomerRepository;
import com.matrix.Project.repository.PasswordResetTokenRepository;
import com.matrix.Project.service.ForgotPasswordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ForgotPasswordServiceImpl implements ForgotPasswordService {
    private final CustomerRepository customerRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final JavaMailSender mailSender;
    private final BCryptPasswordEncoder passwordEncoder;
    public void sendResetToken(String email) {
        log.info("Sending password reset token to email: {}", email);
       Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Email not found"));

        String token = UUID.randomUUID().toString();
        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setToken(token);
        resetToken.setCustomer(customer);
        resetToken.setExpirationTime(LocalDateTime.now().plusMinutes(15));
        tokenRepository.save(resetToken);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Password Reset");
        message.setText("Click here to reset your password: http://localhost:8080/auth/reset-password?token=" + token);
        mailSender.send(message);
        log.info("Password reset email sent to: {}", email);
    }


    public void resetPassword(String token, String newPassword) {
        log.info("Resetting password using token");
        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid password reset token"));

        if (resetToken.getExpirationTime().isBefore(LocalDateTime.now())) {
            tokenRepository.delete(resetToken);
            log.warn("Password reset token expired");
            throw new RuntimeException("Password reset token has expired");
        }

        Customer customer = resetToken.getCustomer();
        customer.setPassword(passwordEncoder.encode(newPassword));
        customerRepository.save(customer);

        tokenRepository.delete(resetToken);
        log.info("Password reset successful for customer ID: {}", customer.getId());
    }
    public void renewPassword(String email, RenewPasswordRequestDto request) {
        log.info("Renewing password for email: {}", email);
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getOldPassword(), customer.getPassword())) {
            log.warn("Incorrect old password for email: {}", email);
            throw new RuntimeException("Old password is incorrect");
        }


        customer.setPassword(passwordEncoder.encode(request.getNewPassword()));
        customerRepository.save(customer);
        log.info("Password renewed for email: {}", email);
    }
}
