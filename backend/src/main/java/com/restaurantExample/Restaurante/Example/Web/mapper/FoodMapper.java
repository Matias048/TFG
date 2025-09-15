package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.FoodDto;
import com.restaurantExample.Restaurante.Example.Web.model.Food;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { CategoryMapper.class, ImageMapper.class })
public interface FoodMapper extends EntityMapper<FoodDto, Food> {

    @Mapping(source = "foodCategory", target = "foodCategory")

    @Override
    Food toEntity(FoodDto dto);

    @Mapping(source = "foodCategory", target = "foodCategory")

    @Override
    FoodDto toDto(Food entity);


}

