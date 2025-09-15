package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantCompleteDto;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = OrderMapper.class)
public interface RestaurantCompleteMapper extends EntityMapper<RestaurantCompleteDto, Restaurant>{
    @Mapping(source = "orders", target = "orders")
    @Override
    Restaurant toEntity(RestaurantCompleteDto dto);

    @Mapping(source = "orders", target = "orders")
    @Override
    RestaurantCompleteDto toDto(Restaurant entity);

    @Mapping(source = "orders", target = "orders")
    @Override
    List<Restaurant> toEntity(List<RestaurantCompleteDto> dtoList);

    @Mapping(source = "orders", target = "orders")
    @Override
    List<RestaurantCompleteDto> toDto(List<Restaurant> entityList);
}
