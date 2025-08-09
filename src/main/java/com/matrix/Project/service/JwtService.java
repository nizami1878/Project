package com.matrix.Project.service;

import com.matrix.Project.model.entity.Customer;
import io.jsonwebtoken.Claims;

public interface JwtService {
    String issueToken(Customer customer);
    Claims verifyToken(String token);
    String extractUsername(String token);
}
