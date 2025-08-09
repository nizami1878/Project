package com.matrix.Project.service;

import com.matrix.Project.model.CustomerAddRequestDto;
import com.matrix.Project.model.CustomerDto;
import com.matrix.Project.model.CustomerRegistrationDto;


import java.util.List;

public interface CustomerService {
   CustomerDto createCustomer(CustomerAddRequestDto dto);
   CustomerDto updateCustomer(Integer id, CustomerAddRequestDto dto);
    CustomerDto getCustomerById(Integer id);
    List<CustomerDto> getAllCustomers();
    void deleteCustomer(Integer id);
    void activateAndPromoteToAdmin(String username);
}
