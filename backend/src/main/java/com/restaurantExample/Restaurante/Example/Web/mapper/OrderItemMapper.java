package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.OrderItemDto;
import com.restaurantExample.Restaurante.Example.Web.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = FoodMapper.class)
public interface OrderItemMapper extends EntityMapper<OrderItemDto, OrderItem> {
    @Mapping(source = "food", target = "food")
    @Override
    OrderItem toEntity(OrderItemDto dto);

    @Mapping(source = "food", target = "food")
    @Override
    OrderItemDto toDto(OrderItem entity);
}
