package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.TableRequest;
import com.restaurantExample.Restaurante.Example.Web.model.Tables;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TableNumberMapper extends EntityMapper<TableRequest, Tables> {
}
