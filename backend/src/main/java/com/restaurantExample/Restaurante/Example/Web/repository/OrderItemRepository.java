package com.restaurantExample.Restaurante.Example.Web.repository;

import com.restaurantExample.Restaurante.Example.Web.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository  extends JpaRepository<OrderItem, Long> {
}
