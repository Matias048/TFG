package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.Exeptions.ResourceNotFoundException;
import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormDto;
import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormSimpleDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.ContactFormSimpleMapper;
import com.restaurantExample.Restaurante.Example.Web.model.ContactForm;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.ContactFormRepository;
import com.restaurantExample.Restaurante.Example.Web.repository.RestaurantRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ContactFormImpl implements ContactFormService {
    private UserService userService;
    private RestaurantRepository restaurantRepository;
    private ContactFormRepository contactFormRepository;
    private RestaurantService restaurantService;
    private ContactFormSimpleMapper contactFormSimpleMapper;

    @Autowired
    public ContactFormImpl(UserService userService, RestaurantRepository restaurantRepository, ContactFormRepository contactFormRepository, RestaurantService restaurantService, ContactFormSimpleMapper contactFormSimpleMapper) {
        this.userService = userService;
        this.restaurantRepository = restaurantRepository;
        this.contactFormRepository = contactFormRepository;
        this.restaurantService = restaurantService;
        this.contactFormSimpleMapper = contactFormSimpleMapper;
    }


    @Override
    @Transactional
    public String addForm(ContactFormDto form, String jwt) throws Exception {
        if (form == null) {
            throw new IllegalArgumentException("El formulario no puede ser nulo.");
        }

        if (jwt == null || jwt.isBlank()) {
            throw new IllegalArgumentException("El token JWT no puede ser nulo o vacío.");
        }

        User user;
        try {
            user = userService.findUSerByJwtToken(jwt);
            if (user == null) {
                throw new IllegalStateException("No se encontró ningún usuario con el JWT proporcionado.");
            }
        } catch (Exception e) {
            throw new Exception("Error al obtener el usuario desde el JWT.", e);
        }

        Restaurant restaurant;

        restaurant = restaurantRepository.findByName(form.getRestaurantName());
        if (restaurant == null) {
            throw new ResourceNotFoundException("No se encontró el restaurante con el nombre proporcionado.");
        }


        try {
            ContactForm contactForm = new ContactForm();
            contactForm.setRestaurant(restaurant);
            contactForm.setUser(user);
            contactForm.setComentario(form.getComment());
            contactForm.setCreatedAt(new Date());

            contactFormRepository.save(contactForm);
        } catch (Exception e) {
            throw new Exception("Error al guardar el formulario de contacto.", e);
        }

        return "Enviado con Éxito";
    }

    @Override
    public List<ContactFormSimpleDto> getForm(String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);
        Restaurant restaurant = restaurantService.getRestaurantByUserId(user.getId());

        List<ContactForm> contactForms = contactFormRepository.findByRestaurant(restaurant);

        return contactFormSimpleMapper.toDto(contactForms) ;
    }
}
