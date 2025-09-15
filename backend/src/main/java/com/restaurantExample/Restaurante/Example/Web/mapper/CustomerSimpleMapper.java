package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.CustomerSimpleDto;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerSimpleMapper extends EntityMapper<CustomerSimpleDto, User> {
    @Override
    User toEntity(CustomerSimpleDto dto);

    @Override
    CustomerSimpleDto toDto(User entity);
}
