package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.dto.FoodDto;
import com.restaurantExample.Restaurante.Example.Web.service.FoodService;
import com.restaurantExample.Restaurante.Example.Web.service.RestaurantService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.model.Food;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @Autowired
    private UserService userService;

    @Autowired
    private RestaurantService restaurantService;

    @GetMapping("/search")
    public ResponseEntity<List<Food>> searchFood(@RequestHeader("Authorization") String jwt, @RequestParam() String nombre) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);
        List<Food> foods = foodService.searchFood(nombre);
        return new ResponseEntity<>(foods, HttpStatus.CREATED);
    }


    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<FoodDto>> getRestaurantFood(
            @PathVariable Long restaurantId,
            @RequestParam(required = false) String food_category
    ) {
        // Obtener la lista de productos filtrados por categoría si se pasa
        List<FoodDto> foods = foodService.getRestaurantFoods(
                restaurantId,
                food_category
        );

        return new ResponseEntity<>(foods, HttpStatus.OK);
    }
}
