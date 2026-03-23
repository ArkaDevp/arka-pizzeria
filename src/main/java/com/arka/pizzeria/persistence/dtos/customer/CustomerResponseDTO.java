package com.arka.pizzeria.persistence.dtos.customer;

public record CustomerResponseDTO(
        Long idCustomer,
        String name,
        String address,
        String email,
        String phone
) {
}
