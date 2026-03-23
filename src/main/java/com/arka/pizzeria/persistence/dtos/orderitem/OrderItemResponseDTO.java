package com.arka.pizzeria.persistence.dtos.orderitem;

public record OrderItemResponseDTO(
        String namePizza,
        Integer quantity
) {
}
