package com.arka.pizzeria.persistence.dtos.User;

public record UserCreateDTO(
        String username,
        String password,
        String email
){

}
