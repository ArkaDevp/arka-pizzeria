package com.arka.pizzeria.persistence.dtos.customer;

public record CustomerCreateDTO (
        String name,
        String address,
        String email,
        String phone
){
}
