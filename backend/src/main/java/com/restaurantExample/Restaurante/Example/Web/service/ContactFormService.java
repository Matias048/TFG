package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormDto;
import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormSimpleDto;

import java.util.List;

public interface ContactFormService {
    String addForm(ContactFormDto form, String jwt) throws Exception;
    List<ContactFormSimpleDto> getForm(String jwt) throws Exception;
}
