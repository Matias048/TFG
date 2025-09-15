package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.model.Category;

import java.util.List;

public interface CategoryService {
    public Category createCategory(String name, Long id) throws Exception;
    public List<Category> findCateoryByRestaurantId(Long id) throws Exception;
    public Category findCategoryById(Long id) throws Exception;
}
