package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.CartItemDto;
import com.restaurantExample.Restaurante.Example.Web.model.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = FoodMapper.class)
public interface CartItemMapper extends EntityMapper<CartItemDto, CartItem>{
    @Mapping(source = "food", target = "food")
    @Override
    CartItem toEntity(CartItemDto dto);

    @Mapping(source = "food", target = "food")
    @Override
    CartItemDto toDto(CartItem entity);
}
