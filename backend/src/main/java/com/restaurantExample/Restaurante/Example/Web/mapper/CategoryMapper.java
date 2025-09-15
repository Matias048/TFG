package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.CategoryDto;
import com.restaurantExample.Restaurante.Example.Web.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper extends EntityMapper<CategoryDto,Category> {

    @Override
    Category toEntity(CategoryDto dto);

    @Override
    CategoryDto toDto(Category entity);
}
