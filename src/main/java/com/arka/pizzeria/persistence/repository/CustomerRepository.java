package com.arka.pizzeria.persistence.repository;

import com.arka.pizzeria.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository  extends JpaRepository<CustomerEntity, Long> {

    CustomerEntity findByEmail(String email);

    CustomerEntity findByPhone(String phone);
}
