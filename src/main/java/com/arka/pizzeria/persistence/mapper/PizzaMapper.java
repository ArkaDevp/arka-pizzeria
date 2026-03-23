package com.arka.pizzeria.persistence.mapper;
import com.arka.pizzeria.persistence.dtos.pizza.PizzaCreateDTO;
import com.arka.pizzeria.persistence.dtos.pizza.PizzaResponseDTO;
import com.arka.pizzeria.persistence.entity.PizzaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface PizzaMapper {
     PizzaResponseDTO toPizzaResponseDTO(PizzaEntity pizzaEntity);

     List<PizzaResponseDTO> toPizzaResponseDTOList(List<PizzaEntity> pizzaEntityList);

     @Mapping(target = "idPizza", ignore = true)
     PizzaEntity toEntityToCreate(PizzaCreateDTO pizzaCreateDTO);

     @Mapping(target = "idPizza", ignore = true)
     void updateEntityFromDTO(PizzaCreateDTO pizzaCreateDTO, @MappingTarget PizzaEntity pizzaEntity);

}
