package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.CartDto;
import com.restaurantExample.Restaurante.Example.Web.model.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CustomerSimpleMapper.class, CartItemMapper.class, RestaurantSimpleMapper.class})
public interface CartMapper extends EntityMapper<CartDto, Cart> {
    @Mapping(source = "customer", target = "customer")
    @Override
    Cart toEntity(CartDto dto);

    @Mapping(source = "customer", target = "customer")
    @Override
    CartDto toDto(Cart entity);
}
