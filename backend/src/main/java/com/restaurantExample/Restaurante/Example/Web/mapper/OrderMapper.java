package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.OrderDto;
import com.restaurantExample.Restaurante.Example.Web.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class, TableNumberMapper.class})
public interface OrderMapper extends EntityMapper<OrderDto, Order> {
    @Mapping(source = "items", target = "items")
    @Override
    Order toEntity(OrderDto dto);

    @Mapping(source = "items", target = "items")
    @Override
    OrderDto toDto(Order entity);
}
