package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantCompleteDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.RestaurantCompleteMapper;
import com.restaurantExample.Restaurante.Example.Web.service.RestaurantService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantDto;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private UserService userService;

    @Autowired
    private RestaurantCompleteMapper restaurantCompleteMapper;


    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> searchRestaurant(@RequestHeader("Authorization") String jwt, @RequestParam String nombre) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        List<Restaurant> restaurant = restaurantService.searchRestaurantByName(nombre);
        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<RestaurantCompleteDto>> getAllRestaurant(@RequestHeader("Authorization") String jwt
    ) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        List<Restaurant> restaurant = restaurantService.getAllRestaurants();
        return new ResponseEntity<>(restaurantCompleteMapper.toDto(restaurant), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> findRestaurantById(@RequestHeader("Authorization") String jwt, @PathVariable Long id
    ) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        Restaurant restaurant = restaurantService.findRestaurantById(id);
        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }

    @PutMapping("/{id}/add-favorites")
    public ResponseEntity<RestaurantDto> addToFavorites(@RequestHeader("Authorization") String jwt, @PathVariable Long id
    ) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        RestaurantDto restaurant = restaurantService.addToFavourites(id, user);
        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }
}
