package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormSimpleDto;
import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantCompleteDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.RestaurantCompleteMapper;
import com.restaurantExample.Restaurante.Example.Web.service.ContactFormService;
import com.restaurantExample.Restaurante.Example.Web.service.RestaurantService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.request.CreateRestaurantRequest;
import com.restaurantExample.Restaurante.Example.Web.response.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/admin/restaurants")
public class AdminRestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private UserService userService;

    @Autowired
    private RestaurantCompleteMapper restaurantCompleteMapper;

    @Autowired
    private ContactFormService contactFormService;

    /* SE PONE EL findUSerByJwtToken(jwt) para saber que rol tiene y para saber si tiene los permisos necesarios para acceder a nuestros endpoints porque
    *  En el App config tenemos bloqueada esta ruta, solo tinen acceso los admins y los propietarios */

    @PostMapping()
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody CreateRestaurantRequest req, @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        if (!user.hasRole("ROLE_RESTAURANT_OWNER")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Solo los dueños pueden crear restaurantes");
        }

        Restaurant restaurant = restaurantService.createRestaurant(req, user);
        return new ResponseEntity<>(restaurant, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(@RequestBody CreateRestaurantRequest req, @RequestHeader("Authorization") String jwt, @PathVariable Long id) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        Restaurant restaurant = restaurantService.updateRestaurant(id, req);
        return new ResponseEntity<>(restaurant, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteRestaurant(@RequestHeader("Authorization") String jwt, @PathVariable Long id) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        restaurantService.deleteRestaurant(id);

        MessageResponse res = new MessageResponse();
        res.setMessage("restaurant deleted successfully");
        return new ResponseEntity<>(res, HttpStatus.OK);
    }


    @PutMapping("/{id}/status")
    public ResponseEntity<Restaurant> updateRestaurantStatus(@RequestHeader("Authorization") String jwt, @PathVariable Long id) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        Restaurant restaurant = restaurantService.updateRestaurantStatus(id);
        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }

    @GetMapping("/user")
    public ResponseEntity<RestaurantCompleteDto> findRestaurantById(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        Restaurant restaurant = restaurantService.getRestaurantByUserId(user.getId());
        return new ResponseEntity<>(restaurantCompleteMapper.toDto(restaurant), HttpStatus.OK);
    }

    @GetMapping("/contact-form")
    public ResponseEntity<List<ContactFormSimpleDto>> getContactForm(@RequestHeader("Authorization") String jwt) throws Exception {
        List<ContactFormSimpleDto> forms = contactFormService.getForm(jwt);
        return new ResponseEntity<>(forms, HttpStatus.OK);
    }


}
