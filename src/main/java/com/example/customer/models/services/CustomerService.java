package com.example.customer.models.services;

import com.example.customer.models.dto.req.CustomerRequestDTO;
import com.example.customer.models.dto.response.CustomerResponseDTO;
import com.example.customer.models.dto.response.LoginRequestDTO;

import java.util.List;

public interface CustomerService {
    CustomerResponseDTO register(CustomerRequestDTO request);


    CustomerResponseDTO getById(Long id);


    List<CustomerResponseDTO> getAll();

    CustomerResponseDTO login(LoginRequestDTO request);

    CustomerResponseDTO update(Long id, CustomerRequestDTO request);

    void delete(Long id);
}
