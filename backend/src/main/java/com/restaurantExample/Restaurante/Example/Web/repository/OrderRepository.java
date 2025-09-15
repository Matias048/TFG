package com.restaurantExample.Restaurante.Example.Web.repository;

import com.restaurantExample.Restaurante.Example.Web.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    public List<Order> findByCustomerId(Long userid);
    public List<Order> findByRestaurantId(Long restaurantid);
}
