package com.example.interviewdemo.controller;

import com.example.interviewdemo.dto.request.CustomerRequest;
import com.example.interviewdemo.dto.response.CustomerResponse;
import com.example.interviewdemo.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customners")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@RequestBody CustomerRequest request){

        CustomerResponse response = customerService.createCustomer(request);

        return ResponseEntity.status(201).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAll() {

        List<CustomerResponse> response = customerService.getAllCustomers();
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id){
        CustomerResponse response = customerService.getCustomerById(id);

        return ResponseEntity.status(200).body(response);
    }

    @PutMapping
    public ResponseEntity<CustomerResponse> update(
            @PathVariable Long id,
            @RequestBody CustomerRequest request){

        CustomerResponse response = customerService.updateCustomer(id, request);

        return ResponseEntity.status(201).body(response);
    }

    public ResponseEntity<Void> delete(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}
