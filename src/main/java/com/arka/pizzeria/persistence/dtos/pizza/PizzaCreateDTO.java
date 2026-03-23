package com.arka.pizzeria.persistence.dtos.pizza;

public record PizzaCreateDTO(
        String name,
        String description,
        Double price,
        Boolean vegetarian,
        Boolean vegan,
        Boolean available
) {
}
