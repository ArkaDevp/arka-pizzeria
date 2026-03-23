package com.arka.pizzeria.persistence.repository;

import com.arka.pizzeria.persistence.entity.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository  extends JpaRepository<OrderItemEntity, Long> {
}
