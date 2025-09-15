package com.restaurantExample.Restaurante.Example.Web.repository;


import com.restaurantExample.Restaurante.Example.Web.model.IngredientsItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IngredientItemRepository extends JpaRepository<IngredientsItem, Long> {
    List<IngredientsItem> findByRestaurantId(Long id);
}
