package com.example.api.service;

import com.example.api.exception.InvalidCredentialsException;
import com.example.api.exception.ResourceNotFoundException;
import com.example.api.model.dto.CustomerRequest;
import com.example.api.model.dto.CustomerResponse;
import com.example.api.model.dto.LoginRequest;
import com.example.api.model.entity.Customer;
import com.example.api.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerResponse register(CustomerRequest request){
        Customer customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        Customer savedCustomer = customerRepository.save(customer);
        return toResponseDTO(savedCustomer);
    }

    public CustomerResponse getById(Long id){
        Customer customer = customerRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer not found"));
        return toResponseDTO(customer);
    }

    public CustomerResponse login(LoginRequest loginRequest){
        Customer customer = customerRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new ResourceNotFoundException("Customer email not found"));
        if(!passwordEncoder.matches(loginRequest.getPassword(),customer.getPassword())){
            throw new InvalidCredentialsException("Wrong Password");
        }
        return toResponseDTO(customer);
    }

    private CustomerResponse toResponseDTO(Customer customer){
        return CustomerResponse.builder()
                .id(customer.getId())
                .email(customer.getEmail())
                .fullName(customer.getFullName())
                .build();
    }
}
