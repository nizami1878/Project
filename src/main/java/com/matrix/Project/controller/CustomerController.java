package com.matrix.Project.controller;

import com.matrix.Project.model.CustomerAddRequestDto;
import com.matrix.Project.model.CustomerDto;
import com.matrix.Project.model.CustomerRegistrationDto;
import com.matrix.Project.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerDto createCustomer(@Valid @RequestBody CustomerAddRequestDto dto) {
        return customerService.createCustomer(dto);
    }
    @PutMapping("/{id}")
    public CustomerDto updateCustomer(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerAddRequestDto dto) {
        return customerService.updateCustomer(id, dto);
    }

    @GetMapping("/{id}")
    public CustomerDto getCustomerById(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    @GetMapping
    public List<CustomerDto> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/promote/{username}")
    public ResponseEntity<String> promoteToAdmin(@PathVariable String username) {
        customerService.activateAndPromoteToAdmin(username);
        return ResponseEntity.ok("User " + username + " promoted to ADMIN and activated.");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
    }
}
