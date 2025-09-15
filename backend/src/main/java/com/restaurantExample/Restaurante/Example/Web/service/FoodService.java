package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.FoodDto;
import com.restaurantExample.Restaurante.Example.Web.model.Category;
import com.restaurantExample.Restaurante.Example.Web.model.Food;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.request.CreateFoodRequest;

import java.util.List;

public interface FoodService {
    public Food createFood(CreateFoodRequest req, Category category, Restaurant restaurant) throws Exception;
    void deleteFood(Long foodId) throws Exception;

    public List<FoodDto> getRestaurantFoods(Long restaurantId, String foodCategory);

    public List<Food> searchFood(String name);
    public Food findFoodById(Long id) throws Exception;
    public Food updateAvailibility(Long foodId) throws Exception;
}
