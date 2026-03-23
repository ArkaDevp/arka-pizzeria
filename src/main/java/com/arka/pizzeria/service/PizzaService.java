package com.arka.pizzeria.service;

import com.arka.pizzeria.persistence.dtos.pizza.PizzaCreateDTO;
import com.arka.pizzeria.persistence.dtos.pizza.PizzaResponseDTO;
import com.arka.pizzeria.persistence.entity.PizzaEntity;
import com.arka.pizzeria.persistence.mapper.PizzaMapper;
import com.arka.pizzeria.persistence.repository.PizzaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PizzaService {
    private final PizzaRepository pizzaRepository;
    private final PizzaMapper pizzaMapper;

    public PizzaService(PizzaRepository pizzaRepository, PizzaMapper pizzaMapper) {
        this.pizzaRepository = pizzaRepository;
        this.pizzaMapper = pizzaMapper;
    }

    public Page<PizzaResponseDTO> getAll(int page, int size){
        Pageable pageable = PageRequest.of(page,size);

        return pizzaRepository.findAll(pageable).map(pizzaMapper::toPizzaResponseDTO);
    }

    public PizzaResponseDTO getById(Long id){
        return pizzaMapper.toPizzaResponseDTO(pizzaRepository.findById(id).orElse(null));
    }

    public PizzaResponseDTO save(PizzaCreateDTO pizzaCreateDTO){
        PizzaEntity newPizza = pizzaMapper.toEntityToCreate(pizzaCreateDTO);

        return pizzaMapper.toPizzaResponseDTO(pizzaRepository.save(newPizza));
    }

    public PizzaResponseDTO update(Long id, PizzaCreateDTO pizzaCreateDTO){
        return pizzaRepository.findById(id).map(existingPizza ->{
            pizzaMapper.updateEntityFromDTO(pizzaCreateDTO, existingPizza);
            return pizzaMapper.toPizzaResponseDTO(pizzaRepository.save(existingPizza));
        }).orElseThrow(() -> new RuntimeException("Pizza not found"));
    }

    public void deleteById(Long id){
        pizzaRepository.findById(id)
                .ifPresentOrElse(
                        exist -> pizzaRepository.delete(exist),
                        () -> { throw new RuntimeException("Pizza not found"); }
                );
    }

    public Page<PizzaResponseDTO> getAvailables(int page, int size, String sortedBy){
        Pageable pageable = PageRequest.of(page,size, Sort.by(sortedBy));

        return pizzaRepository.findByAvailableTrue(pageable).map(pizzaMapper::toPizzaResponseDTO);

    }

    public List<PizzaResponseDTO> getAvailableAndName(String name){
        return pizzaMapper.toPizzaResponseDTOList(pizzaRepository.findByAvailableTrueAndNameContainingIgnoreCase(name));
    }

    public List<PizzaResponseDTO> getAvailableAndDescription(String description){
        return pizzaMapper.toPizzaResponseDTOList(pizzaRepository.findByAvailableTrueAndDescriptionContainingIgnoreCase(description));
    }

    public List<PizzaResponseDTO> getCheapest(double price){
        return pizzaMapper.toPizzaResponseDTOList(pizzaRepository.findTop3ByAvailableTrueAndPriceLessThanEqualOrderByPriceAsc(price));
    }
}
