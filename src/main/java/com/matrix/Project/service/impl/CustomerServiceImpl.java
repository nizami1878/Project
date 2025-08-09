package com.matrix.Project.service.impl;

import com.matrix.Project.exceptions.BadRequestException;
import com.matrix.Project.exceptions.ConflictException;
import com.matrix.Project.exceptions.ResourceNotFoundException;
import com.matrix.Project.mapper.CustomerMapper;
import com.matrix.Project.model.CustomerAddRequestDto;
import com.matrix.Project.model.CustomerDto;
import com.matrix.Project.model.entity.Authority;
import com.matrix.Project.model.entity.Cart;
import com.matrix.Project.model.entity.Customer;
import com.matrix.Project.model.entity.Order;
import com.matrix.Project.repository.CartRepository;
import com.matrix.Project.repository.CustomerRepository;
import com.matrix.Project.repository.OrderRepository;
import com.matrix.Project.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder;
    @Override
    public CustomerDto createCustomer(CustomerAddRequestDto dto) {
        log.info("Creating customer with email: {}", dto.getEmail());
        if (customerRepository.existsByEmail(dto.getEmail())) {
            log.warn("Email already in use: {}", dto.getEmail());
            throw new ConflictException("Email is already in use");
        }
        if (customerRepository.existsByUsername(dto.getUsername())) {
            log.warn("Username already in use: {}", dto.getUsername());
            throw new ConflictException("Username is already in use");
        }
        Customer customer = customerMapper.toEntity(dto);
        if (dto.getCart_id() != null) {
            log.info("Associating customer with cart ID: {}", dto.getCart_id());
            Cart cart = cartRepository.findById(dto.getCart_id())
                    .orElseThrow(() -> new ResourceNotFoundException("Cart not found with ID: " + dto.getCart_id()));

            if (cart.getCustomer() != null) {
                log.warn("Cart already assigned to another customer: {}", dto.getCart_id());
                throw new BadRequestException("This cart is already assigned to another customer.");
            }

            cart.setCustomer(customer);
            customer.setCart(cart);
        }
        customer.setPassword(passwordEncoder.encode(dto.getPassword()));
        customer.setUsername(dto.getUsername());
        Customer savedCustomer = customerRepository.save(customer);

        Authority authority = new Authority();
        authority.setAuthority("USER");
        authority.setCustomer(savedCustomer);

        savedCustomer.setAuthorities(Set.of(authority));

        log.info("Customer created with ID: {}", savedCustomer.getId());
        return customerMapper.toDTO(customerRepository.save(savedCustomer));
    }
    @Override
    public CustomerDto updateCustomer(Integer id, CustomerAddRequestDto dto) {
        log.info("Updating customer with ID: {}", id);
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));

        if (!existingCustomer.getEmail().equals(dto.getEmail()) &&
                customerRepository.existsByEmail(dto.getEmail())) {
            log.warn("Email already in use: {}", dto.getEmail());
            throw new ConflictException("Email is already in use");
        }
        if (!existingCustomer.getUsername().equals(dto.getUsername()) &&
                customerRepository.existsByUsername(dto.getUsername())) {
            log.warn("Username already in use: {}", dto.getUsername());
            throw new ConflictException("Username is already in use");
        }

        existingCustomer.setEmail(dto.getEmail());
        existingCustomer.setPassword(passwordEncoder.encode(dto.getPassword()));
        existingCustomer.setUsername(dto.getUsername());

        Customer saved = customerRepository.save(existingCustomer);
        log.info("Customer updated with ID: {}", saved.getId());
        return customerMapper.toDTO(saved);
    }
    @Override
    public CustomerDto getCustomerById(Integer id) {
        log.info("Fetching customer with ID: {}", id);
        Customer customer = customerRepository.findByIdWithAssociations(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));

        List<Order> orders = orderRepository.findAllByCustomerIdWithDetails(id);
        customer.setOrders(orders);
        log.info("Customer retrieved with ID: {}", id);
        return customerMapper.toDTO(customer);
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        log.info("Fetching all customers");
        List<Customer> customers = customerRepository.findAllWithAssociations();

        customers.forEach(c -> {
            List<Order> orders = orderRepository.findAllByCustomerIdWithDetails(c.getId());
            c.setOrders(orders);
        });
        log.info("Total customers fetched: {}", customers.size());
        return customers.stream()
                .map(customerMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCustomer(Integer id) {
        log.info("Deleting customer with ID: {}", id);
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        customerRepository.delete(customer);
        log.info("Customer deleted with ID: {}", id);
    }
    public void activateAndPromoteToAdmin(String username) {
        log.info("Promoting user to admin: {}", username);
        Customer customer = customerRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        boolean isAlreadyAdmin = customer.getAuthorities().stream()
                .anyMatch(auth -> "ADMIN".equals(auth.getAuthority()));

        if (isAlreadyAdmin) {
            log.warn("User is already an ADMIN: {}", username);
            throw new IllegalStateException("User is already an ADMIN.");
        }

        customer.setAccountNonExpired(true);
        customer.setAccountNonLocked(true);
        customer.setCredentialsNonExpired(true);
        customer.setEnabled(true);

        for (Authority authority : customer.getAuthorities()) {
            if ("USER".equals(authority.getAuthority())) {
                authority.setAuthority("ADMIN");
                break;
            }
        }

        customerRepository.save(customer);
        log.info("User promoted to ADMIN: {}", username);
    }
}
