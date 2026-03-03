package com.example.interviewdemo.service;

import com.example.interviewdemo.dto.request.CustomerRequest;
import com.example.interviewdemo.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);

    List<CustomerResponse> getAllCustomers();
}
