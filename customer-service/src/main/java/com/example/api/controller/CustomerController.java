package com.example.api.controller;

import com.example.api.model.dto.CustomerRequest;
import com.example.api.model.dto.CustomerResponse;
import com.example.api.model.dto.LoginRequest;
import com.example.api.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    @PostMapping("/register")
    public ResponseEntity<CustomerResponse> register(@Valid @RequestBody CustomerRequest customerRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.register(customerRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id){
        return ResponseEntity.ok(customerService.getById(id));
    }

    @PutMapping("/login")
    public ResponseEntity<CustomerResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(customerService.login(loginRequest));
    }

}
