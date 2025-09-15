package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantSimpleDto;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RestaurantSimpleMapper extends EntityMapper<RestaurantSimpleDto, Restaurant> {
    @Override
    Restaurant toEntity(RestaurantSimpleDto dto);

    @Override
    RestaurantSimpleDto toDto(Restaurant entity);
}
