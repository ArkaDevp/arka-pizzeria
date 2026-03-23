package com.arka.pizzeria.web.controller;

import com.arka.pizzeria.persistence.dtos.customer.CustomerCreateDTO;
import com.arka.pizzeria.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity createCustomer(@Valid @RequestBody CustomerCreateDTO customerCreateDTO){
        if(customerService.createCustomer(customerCreateDTO) != null){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{email}")
    public ResponseEntity getByEmail(@PathVariable String email){
        if(customerService.findByEmail(email) != null){
            return new ResponseEntity<>(customerService.findByEmail(email), HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
