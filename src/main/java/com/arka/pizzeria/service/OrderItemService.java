package com.arka.pizzeria.service;

import com.arka.pizzeria.persistence.repository.OrderItemRepository;
import com.arka.pizzeria.persistence.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }
}
