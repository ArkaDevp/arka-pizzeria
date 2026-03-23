package com.arka.pizzeria.persistence.dtos.pizza;

public record PizzaResponseDTO(
        Long idPizza,
        String name,
        String description,
        Double price,
        Boolean vegetarian,
        Boolean vegan,
        Boolean available
) {
}
