package com.example.interviewdemo.service;

import com.example.interviewdemo.dto.request.CustomerRequest;
import com.example.interviewdemo.dto.response.CustomerResponse;
import com.example.interviewdemo.entity.Customer;
import com.example.interviewdemo.mapper.CustomerMapper;
import com.example.interviewdemo.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository repository;


    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {

        repository.findByEmail(request.getEmail())
                .ifPresent(customer -> {throw new RuntimeException("Email already exists");});
        Customer savedCustomer = repository.save((CustomerMapper.toEntity(request)));
        return CustomerMapper.toDto(savedCustomer);
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {

        Customer customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer Not found"));
        return CustomerMapper.toDto(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {

        return  repository.findAll()
                .stream()
                .map(CustomerMapper::toDto)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest request) {

        Customer customer = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Customer not found"));
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        return CustomerMapper.toDto(customer);
    }

    @Override
    public void deleteCustomer(Long id) {

        if(!repository.existsById(id)){
            throw  new RuntimeException("Customer not found");
        }
        repository.deleteById(id);
    }
}
