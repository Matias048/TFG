package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantDto;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.request.CreateRestaurantRequest;

import java.util.List;

public interface RestaurantService {
    public Restaurant createRestaurant (CreateRestaurantRequest req, User user);
    public Restaurant updateRestaurant (Long restauranId, CreateRestaurantRequest updatedRestaurant) throws Exception;
    public void deleteRestaurant (Long restauranId) throws Exception;
    public List <Restaurant> getAllRestaurants();
    public List <Restaurant> searchRestaurantByName (String name);
    public Restaurant findRestaurantById (Long id) throws Exception;
    public Restaurant getRestaurantByUserId(Long userId) throws Exception;
    public RestaurantDto addToFavourites (Long restauranId, User user) throws Exception;
    public Restaurant updateRestaurantStatus (Long idRestaurant) throws Exception;
}
