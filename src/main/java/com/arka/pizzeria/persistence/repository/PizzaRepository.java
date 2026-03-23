package com.arka.pizzeria.persistence.repository;

import com.arka.pizzeria.persistence.entity.PizzaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PizzaRepository extends JpaRepository<PizzaEntity, Long> {
    Page<PizzaEntity> findByAvailableTrue(Pageable pageable);

    List<PizzaEntity> findByAvailableTrueAndNameContainingIgnoreCase(String name);

    List<PizzaEntity> findByAvailableTrueAndDescriptionContainingIgnoreCase(String description);

    List<PizzaEntity> findTop3ByAvailableTrueAndPriceLessThanEqualOrderByPriceAsc(double price);
}
