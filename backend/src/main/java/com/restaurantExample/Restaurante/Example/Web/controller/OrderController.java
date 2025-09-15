package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.dto.OrderDto;
import com.restaurantExample.Restaurante.Example.Web.response.PaymentResponse;
import com.restaurantExample.Restaurante.Example.Web.service.OrderService;
import com.restaurantExample.Restaurante.Example.Web.service.PaymentService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.model.Order;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.request.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/order")
    public ResponseEntity<PaymentResponse> createOrder(@RequestBody OrderRequest req, @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);
        OrderDto order = orderService.createOrder(req, user);
        PaymentResponse res = paymentService.createPaymentLink(order);
        return new ResponseEntity<>(res,HttpStatus.OK);
    }

    @GetMapping("/order/user")
    public ResponseEntity<List<Order>> getOrderHistory(
            @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);
        List<Order> orders = orderService.getUsersOrder(user.getId());
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
}
