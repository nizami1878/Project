package com.matrix.Project.service.impl;

import com.matrix.Project.service.JwtService;
import com.matrix.Project.model.entity.Customer;
import com.matrix.Project.repository.CustomerRepository;
import com.matrix.Project.service.AuthService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private static final String ROLE_CLAIM = "roles";
    private static final String AUTH_HEADER = "Authorization";
    private static final String BEARER = "bearer";
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<Authentication> getAuthentication(HttpServletRequest request) {
        log.info("End getAuthentication");
        return Optional.ofNullable(request.getHeader(AUTH_HEADER))
                .filter(this::isBearerAuth)
                .flatMap(this::getAuthenticationBearer);

    }

    private boolean isBearerAuth(String header) {
        return header.toLowerCase().startsWith(BEARER);
    }

    private Optional<Authentication> getAuthenticationBearer(String header) {
        log.info("Start getAuthenticationBearer");
        String token = header.substring("Bearer".length()).trim();
        Claims claims = jwtService.verifyToken(token);
        log.info("claims parsed {}", claims);
        if (claims.getExpiration().before(new Date())) {
            log.warn("Token expired");
            log.info("End getAuthenticationBearer");
            return Optional.empty();
        }
        log.info("End getAuthenticationBearer");
        return Optional.of(getAuthenticationBearer(claims));
    }

    private Authentication getAuthenticationBearer(Claims claims) {
        log.info("Start getAuthenticationBearer (claims)");
        List<?> roles = claims.get(ROLE_CLAIM, List.class);
        List<GrantedAuthority> authorityList = roles
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.toString()))
                .collect(Collectors.toList());
        log.info("End getAuthenticationBearer (claims)");
        return new UsernamePasswordAuthenticationToken(
                userDetailsService.loadUserByUsername(claims.getSubject()),
                null,
                authorityList
        );
    }

    @Override
    public String login(String username, String password) {
        log.info("Start login for user: {}", username);
        Customer customer = (Customer) userDetailsService.loadUserByUsername(username);

        if (customer == null) {
            log.warn("User not found: {}", username);
            throw new RuntimeException("User not found");
        }

        if (!passwordEncoder.matches(password, customer.getPassword())) {
            log.warn("Invalid password for user: {}", username);
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtService.issueToken(customer);

        customer.setIssueToken(token);
        customerRepository.save(customer);
        log.info("End login for user: {}", username);
        return token;
    }


    @Override
    public void logout(HttpServletRequest request) {
        log.info("Start logout");
        try {
            String authHeader = request.getHeader("Authorization");

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                log.warn("Invalid Authorization header");
                throw new RuntimeException("Invalid Authorization header");
            }

            String token = authHeader.substring(7);
            String username = jwtService.extractUsername(token);

            customerRepository.findByUsername(username).ifPresent(user -> {
                user.setIssueToken(null);
                customerRepository.save(user);
                log.info("Token cleared for user: {}", username);
            });

        } catch (Exception e) {
            log.error("Logout failed: {}", e.getMessage());
            throw new RuntimeException("Logout failed: " + e.getMessage());
        }

        log.info("End logout");

}}
