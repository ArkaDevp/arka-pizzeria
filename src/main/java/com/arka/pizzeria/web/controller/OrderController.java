package com.arka.pizzeria.web.controller;

import com.arka.pizzeria.persistence.dtos.order.OrderCreateDTO;
import com.arka.pizzeria.persistence.dtos.order.OrderResponseDTO;
import com.arka.pizzeria.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity createOrder(@Valid @RequestBody OrderCreateDTO orderCreateDTO){
        orderService.createOrden(orderCreateDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAll(){
        return new ResponseEntity<>(orderService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<List<OrderResponseDTO>> getAllByIdCostumer(@PathVariable Long id){
        return new ResponseEntity<>(orderService.findByIdCustomer(id), HttpStatus.OK);
    }

    @GetMapping("/today")
    public ResponseEntity<List<OrderResponseDTO>> getAllToday() {
        return new ResponseEntity<>(orderService.findAllToday(), HttpStatus.OK);
    }

    @GetMapping("/outside")
    public ResponseEntity<List<OrderResponseDTO>> getAllOutside() {
        return new ResponseEntity<>(orderService.findOutsideOrders(), HttpStatus.OK);
    }
}
