package com.arka.pizzeria.web.controller;

import com.arka.pizzeria.persistence.dtos.pizza.PizzaCreateDTO;
import com.arka.pizzeria.persistence.dtos.pizza.PizzaResponseDTO;
import com.arka.pizzeria.service.PizzaService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pizzas")
public class PizzaController {
    private final PizzaService pizzaService;

    public PizzaController(PizzaService pizzaService) {
        this.pizzaService = pizzaService;
    }

    @GetMapping
    public ResponseEntity<Page<PizzaResponseDTO>> getAll(@RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "10") int size){
        return ResponseEntity.ok(pizzaService.getAll(page,size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PizzaResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(pizzaService.getById(id));
    }

    @GetMapping("/availables")
    public ResponseEntity<Page<PizzaResponseDTO>> getAvailables(@RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "10") int size,
                                                                @RequestParam(defaultValue = "price") String sortedBy){
        return new ResponseEntity<>(pizzaService.getAvailables(page,size,sortedBy), HttpStatus.OK);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<PizzaResponseDTO>> getAvailableAndName(@PathVariable String name){
        return new ResponseEntity<>(pizzaService.getAvailableAndName(name), HttpStatus.OK);
    }

    @GetMapping("with/{description}")
    public ResponseEntity<List<PizzaResponseDTO>> getAvailableAndDescription(@PathVariable String description){
        return new ResponseEntity<>(pizzaService.getAvailableAndDescription(description), HttpStatus.OK);
    }

    @GetMapping("/cheapest/{price}")
    public ResponseEntity<List<PizzaResponseDTO>> getCheapest(@PathVariable double price){
        return new ResponseEntity<>(pizzaService.getCheapest(price), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PizzaResponseDTO> create(@RequestBody PizzaCreateDTO pizzaCreateDTO){
        return new ResponseEntity<>(pizzaService.save(pizzaCreateDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PizzaResponseDTO> update(@PathVariable Long id, @RequestBody PizzaCreateDTO pizzaCreateDTO){
        return ResponseEntity.ok(pizzaService.update(id, pizzaCreateDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        pizzaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
