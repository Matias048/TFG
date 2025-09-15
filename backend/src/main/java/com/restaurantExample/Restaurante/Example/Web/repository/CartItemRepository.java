package com.restaurantExample.Restaurante.Example.Web.repository;

import com.restaurantExample.Restaurante.Example.Web.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    @Query("SELECT ci.food.restaurant.id FROM CartItem ci WHERE ci.id = :cartItemId")
    Long findRestaurantIdByCartItemId(@Param("cartItemId") Long cartItemId);
}