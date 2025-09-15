package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.dto.CategoryDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.CategoryMapper;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.repository.RestaurantRepository;
import com.restaurantExample.Restaurante.Example.Web.service.CategoryService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.model.Category;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {
    @Autowired
    private UserService userService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @PostMapping("/admin/category")
    public ResponseEntity <Category> createCategory(@RequestBody Category category, @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        Category createdCategory = categoryService.createCategory(category.getName(),user.getId());

        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }
    //obtener las categorías del restaurante al que el usuario está asociado
    //Buscar a que restaurante esta asociado el usuario y te devuelve las categorias de ese restaurante
    @GetMapping("/category/restaurant")
    public ResponseEntity <List<CategoryDto>> getRestaurantCategory(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        Restaurant restaurant = restaurantRepository.findByOwnerId(user.getId());

        List<Category> categories = categoryService.findCateoryByRestaurantId(restaurant.getId());

        return new ResponseEntity<>(categoryMapper.toDto(categories), HttpStatus.CREATED);
    }
}
