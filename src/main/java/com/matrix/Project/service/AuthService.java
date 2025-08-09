package com.matrix.Project.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;

import java.util.Optional;

public interface AuthService {
    Optional<Authentication> getAuthentication(HttpServletRequest request);
    String login(String username, String password);
    void logout(HttpServletRequest request);
}
