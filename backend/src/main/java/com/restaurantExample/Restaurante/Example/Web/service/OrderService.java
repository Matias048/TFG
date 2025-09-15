package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.OrderDto;
import com.restaurantExample.Restaurante.Example.Web.model.Order;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.request.OrderRequest;

import java.util.List;

public interface OrderService {

    public OrderDto createOrder(OrderRequest order, User user) throws Exception;

    public Order updateOrder(Long orderId, String orderStatus) throws Exception;

    public void cancelOrder(Long orderId) throws Exception;

    public List<Order> getUsersOrder(Long userId) throws Exception;

    public List<Order> getRestaurantsOrder(Long restaurantId, String orderStatus) throws Exception;

    public Order findOrderById(Long orderId) throws Exception;
}
