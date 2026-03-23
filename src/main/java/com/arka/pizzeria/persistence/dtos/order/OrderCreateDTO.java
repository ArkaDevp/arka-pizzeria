package com.arka.pizzeria.persistence.dtos.order;

import com.arka.pizzeria.persistence.dtos.orderitem.OrderItemRequestDTO;
import jakarta.validation.constraints.NotNull;

import java.util.List;


public record OrderCreateDTO(
        @NotNull
        Long idCustomer,
        @NotNull
        List<OrderItemRequestDTO> items,
        String method,
        String additionalNotes
) {
}
