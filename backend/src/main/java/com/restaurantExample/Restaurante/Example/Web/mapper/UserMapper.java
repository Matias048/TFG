package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.UserDto;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = OrderMapper.class)
public interface UserMapper extends EntityMapper<UserDto, User> {
    @Mapping(source = "orders", target = "orders")
    @Override
    User toEntity(UserDto dto);

    @Mapping(source = "orders", target = "orders")
    @Override
    UserDto toDto(User entity);
}
