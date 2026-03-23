package com.arka.pizzeria.persistence.dtos.order;

import com.arka.pizzeria.persistence.dtos.orderitem.OrderItemResponseDTO;

import java.util.List;

public record OrderResponseDTO (
        String idOrder,
        String nameCustomer,
        String date,
        List<OrderItemResponseDTO> items,
        String total,
        String method,
        String additionalNotes
){
}
