package com.arka.pizzeria.persistence.dtos.orderitem;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderItemRequestDTO(
        @NotNull
        Long idPizza,
        @NotNull @Min(1)
        Integer quantity
) {
}
