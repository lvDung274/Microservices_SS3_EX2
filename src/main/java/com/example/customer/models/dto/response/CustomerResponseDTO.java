package com.example.customer.models.dto.response;

public record CustomerResponseDTO(
        Long id,
        String fullName,
        String email
) {
}
