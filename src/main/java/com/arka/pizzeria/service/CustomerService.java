package com.arka.pizzeria.service;

import com.arka.pizzeria.persistence.dtos.customer.CustomerCreateDTO;
import com.arka.pizzeria.persistence.dtos.customer.CustomerResponseDTO;
import com.arka.pizzeria.persistence.dtos.order.OrderResponseDTO;
import com.arka.pizzeria.persistence.entity.CustomerEntity;
import com.arka.pizzeria.persistence.mapper.CustomerMapper;
import com.arka.pizzeria.persistence.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    public CustomerService(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    public CustomerEntity createCustomer(CustomerCreateDTO customerCreateDTO){
        CustomerEntity customer = new CustomerEntity();
        if(customerRepository.findByEmail(customerCreateDTO.email()) != null){
            customer.setName(customerCreateDTO.name());
            customer.setOrders(new ArrayList<>());
            customer.setAddress(customerCreateDTO.address());
            customer.setEmail(customerCreateDTO.email());
            customer.setPhone(customerCreateDTO.phone());
            return customerRepository.save(customer);
        }else {
            return null;
        }
    }

    public CustomerResponseDTO findByEmail(String email){
        CustomerEntity customer = customerRepository.findByEmail(email);
        if(customer != null){
            return customerMapper.toCustomerResponseDTO(customer);
        }
        return null;
    }
}
