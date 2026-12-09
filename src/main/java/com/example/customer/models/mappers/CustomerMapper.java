package com.example.customer.models.mappers;

import com.example.customer.models.dto.req.CustomerRequestDTO;
import com.example.customer.models.dto.response.CustomerResponseDTO;
import com.example.customer.models.entities.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerResponseDTO toResponseDTO(Customer entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    Customer toEntity(CustomerRequestDTO req);
}
