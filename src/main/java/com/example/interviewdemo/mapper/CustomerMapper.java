package com.example.interviewdemo.mapper;

import com.example.interviewdemo.dto.request.CustomerRequest;
import com.example.interviewdemo.dto.response.CustomerResponse;
import com.example.interviewdemo.entity.Customer;

public class CustomerMapper {

   public static Customer toEntity (CustomerRequest request){
       return Customer.builder()
               .firstName(request.getFirstName())
               .lastName(request.getLastName())
               .email(request.getEmail())
               .build();
   }

    public static CustomerResponse toDto (Customer customer){
        return CustomerResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .build();
    }
}
