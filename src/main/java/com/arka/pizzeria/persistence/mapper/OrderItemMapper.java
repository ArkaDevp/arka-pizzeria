package com.arka.pizzeria.persistence.mapper;

import com.arka.pizzeria.persistence.dtos.orderitem.OrderItemResponseDTO;
import com.arka.pizzeria.persistence.entity.OrderItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface OrderItemMapper {
    @Mapping(source = "pizza.name", target = "namePizza")
    @Mapping(source = "quantity", target = "quantity")
    OrderItemResponseDTO toOrderItemResponseDTO(OrderItemEntity orderItemEntity);

    List<OrderItemResponseDTO> toListOrderItemResponseDTO(List<OrderItemEntity> orderItemEntities);
}
