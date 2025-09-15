package com.restaurantExample.Restaurante.Example.Web.mapper;

import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormSimpleDto;
import com.restaurantExample.Restaurante.Example.Web.model.ContactForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = CustomerSimpleMapper.class)
public interface ContactFormSimpleMapper extends EntityMapper <ContactFormSimpleDto, ContactForm>{

    @Mapping(source = "user", target = "user")
    @Override
    List<ContactForm> toEntity(List<ContactFormSimpleDto> dtoList);

    @Mapping(source = "user", target = "user")
    @Override
    List<ContactFormSimpleDto> toDto(List<ContactForm> entityList);
}
