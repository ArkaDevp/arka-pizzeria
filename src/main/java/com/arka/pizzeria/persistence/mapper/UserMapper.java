package com.arka.pizzeria.persistence.mapper;

import com.arka.pizzeria.persistence.dtos.User.UserCreateDTO;
import com.arka.pizzeria.persistence.dtos.User.UserResponseDTO;
import com.arka.pizzeria.persistence.entity.user.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDTO toUserResponseDTO(UserEntity user);
    List<UserResponseDTO> toUserResponseDTOList(List<UserResponseDTO> userResponseDTOS);

    @Mapping(target = "locked", ignore = true)
    @Mapping(target = "disabled", ignore = true)
    UserEntity toEntity(UserCreateDTO userCreateDTO);
}
