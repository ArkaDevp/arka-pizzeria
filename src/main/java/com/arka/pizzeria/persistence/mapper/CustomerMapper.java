package com.arka.pizzeria.persistence.mapper;

import com.arka.pizzeria.persistence.dtos.customer.CustomerCreateDTO;
import com.arka.pizzeria.persistence.dtos.customer.CustomerResponseDTO;
import com.arka.pizzeria.persistence.entity.CustomerEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface CustomerMapper {
    @Mapping(target = "idCustomer", ignore = true)
    @Mapping(target = "orders", ignore = true)
    CustomerEntity toEntityToCreate(CustomerCreateDTO customerCreateDTO);

    CustomerResponseDTO toCustomerResponseDTO(CustomerEntity customerEntity);

    List<CustomerResponseDTO> toCustomerResponseDTOs(List<CustomerEntity> customerEntities);
}
