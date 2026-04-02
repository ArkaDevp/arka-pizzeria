package com.arka.pizzeria.service;

import com.arka.pizzeria.persistence.dtos.order.OrderCreateDTO;
import com.arka.pizzeria.persistence.dtos.order.OrderResponseDTO;
import com.arka.pizzeria.persistence.dtos.orderitem.OrderItemRequestDTO;
import com.arka.pizzeria.persistence.entity.CustomerEntity;
import com.arka.pizzeria.persistence.entity.OrderEntity;
import com.arka.pizzeria.persistence.entity.OrderItemEntity;
import com.arka.pizzeria.persistence.entity.PizzaEntity;
import com.arka.pizzeria.persistence.mapper.OrderMapper;
import com.arka.pizzeria.persistence.repository.CustomerRepository;
import com.arka.pizzeria.persistence.repository.OrderRepository;
import com.arka.pizzeria.persistence.repository.PizzaRepository;
import com.arka.pizzeria.utility.exceptions.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final PizzaRepository pizzaRepository;
    private final CustomerRepository customerRepository;
    private final OrderMapper orderMapper;

    private final static String DELIVERY = "D";
    private final static String CARRYOUT = "C";
    private final static String ON_SITE = "S";

    public OrderService(OrderRepository orderRepository, PizzaRepository pizzaRepository, CustomerRepository customerRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.pizzaRepository = pizzaRepository;
        this.customerRepository = customerRepository;
        this.orderMapper = orderMapper;
    }
    @Transactional
    public void createOrden(OrderCreateDTO orderCreateDTO){
        CustomerEntity customer = customerRepository.findById(orderCreateDTO.idCustomer())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        if(customer != null){
            OrderEntity order = new OrderEntity();

            order.setCustomer(customer);
            order.setDate(LocalDateTime.now());
            order.setMethod(orderCreateDTO.method());
            order.setAdditionalNotes(orderCreateDTO.additionalNotes());
            order.setOrderItems(new ArrayList<>());

            Double total = 0.0;

            for (OrderItemRequestDTO item : orderCreateDTO.items()){
                PizzaEntity pizza = pizzaRepository.findById(item.idPizza())
                        .orElseThrow(() -> new EntityNotFoundException("Pizza not found"));

                OrderItemEntity itemEntity = new OrderItemEntity();

                itemEntity.setOrder(order);
                itemEntity.setPizza(pizza);
                itemEntity.setPrice(pizza.getPrice());
                itemEntity.setQuantity(item.quantity());

                order.getOrderItems().add(itemEntity);

                total += pizza.getPrice() * item.quantity();
            }

            order.setTotal(total);

            orderRepository.save(order);
        }
    }

    public List<OrderResponseDTO> findAll(){
        List<OrderEntity> orderEntities = orderRepository.findAll();

        return orderMapper.toListOrderResponseDTO(orderEntities);
    }

    @Secured("ROLE_ADMIN")
    public List<OrderResponseDTO> findByIdCustomer(Long id){
        List<OrderEntity> orderEntities = orderRepository.findByCustomer_IdCustomer(id);

        return orderMapper.toListOrderResponseDTO(orderEntities);
    }

    public List<OrderResponseDTO> findAllToday(){
        LocalDateTime date = LocalDate.now().atTime(0,0,0);

        return orderMapper.toListOrderResponseDTO(orderRepository.findAllByDateAfter(date));
    }

    public List<OrderResponseDTO> findOutsideOrders(){
        List<String> list = Arrays.asList(DELIVERY,CARRYOUT);

        return orderMapper.toListOrderResponseDTO(orderRepository.findAllByMethodIn(list));
    }
}
