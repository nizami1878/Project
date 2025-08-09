package com.matrix.Project.service.impl;

import com.matrix.Project.service.JwtService;
import com.matrix.Project.model.entity.Authority;
import com.matrix.Project.model.entity.Customer;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
@Service
@Slf4j
public class JwtServiceImpl implements JwtService {
    @Value("${issue.key}")
    private String issueKey;
    private Key key;

    @PostConstruct
    public void init() {
        log.info("Initializing JWT key");
        byte[] keyBytes = Decoders.BASE64.decode(issueKey);
        this.key= Keys.hmacShaKeyFor(keyBytes);
        log.info("JWT key initialized successfully");
    }

    @Override
    public String issueToken(Customer customer) {
        log.info("Issuing JWT token for customer: {}", customer.getUsername());
        List<String> authorities = customer
                .getAuthorities()
                .stream()
                .map(Authority::getAuthority)
                .toList();
        final JwtBuilder jwtBuilder = Jwts.builder()
                .setSubject(customer.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plus(Duration.ofSeconds(6000000))))
                .addClaims(Map.of("roles", authorities))
                .setHeader(Map.of("type", "JWT"))
                .signWith(key, SignatureAlgorithm.HS256);
        log.info("JWT token issued for customer: {}", customer.getUsername());
        return jwtBuilder.compact();
    }
    @Override
    public Claims verifyToken(String token){
        log.info("Verifying JWT token");
        return Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    @Override
    public String extractUsername(String token) {
        log.info("Extracted username from token");
        return verifyToken(token).getSubject();
    }

}
