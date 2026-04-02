package com.arka.pizzeria.persistence.dtos.User;

public record UserResponseDTO(
        String username,
        String email,
        Boolean locked,
        Boolean disabled
) {
}
