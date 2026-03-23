package com.arka.pizzeria.persistence.mapper;

import com.arka.pizzeria.persistence.dtos.order.OrderResponseDTO;
import com.arka.pizzeria.persistence.entity.OrderEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                OrderItemMapper.class
        },
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface OrderMapper {
    @Mapping(source = "idOrder", target = "idOrder")
    @Mapping(source = "customer.name", target = "nameCustomer")
    @Mapping(source = "date", target = "date")
    @Mapping(source = "orderItems", target = "items")
    @Mapping(source = "total", target = "total")
    @Mapping(source = "method", target = "method")
    @Mapping(source = "additionalNotes", target = "additionalNotes")
    OrderResponseDTO toOrderResponseDTO(OrderEntity orderEntity);

    List<OrderResponseDTO> toListOrderResponseDTO(List<OrderEntity> orderEntities);
}
