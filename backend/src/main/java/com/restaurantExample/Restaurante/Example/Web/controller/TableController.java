package com.restaurantExample.Restaurante.Example.Web.controller;


import com.restaurantExample.Restaurante.Example.Web.dto.OrderDto;
import com.restaurantExample.Restaurante.Example.Web.dto.TableRequest;
import com.restaurantExample.Restaurante.Example.Web.model.Order;
import com.restaurantExample.Restaurante.Example.Web.model.Tables;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.OrderRepository;
import com.restaurantExample.Restaurante.Example.Web.repository.TableRepository;
import com.restaurantExample.Restaurante.Example.Web.request.OrderRequest;
import com.restaurantExample.Restaurante.Example.Web.response.PaymentResponse;
import com.restaurantExample.Restaurante.Example.Web.service.OrderService;
import com.restaurantExample.Restaurante.Example.Web.service.PaymentService;
import com.restaurantExample.Restaurante.Example.Web.service.TableService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TableController {
    @Autowired
    private TableRepository tableRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private TableService tableService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @PutMapping("/tables/{tableNumber}/activate")
    public ResponseEntity<?> activateTable(@PathVariable int tableNumber) {
        Tables table = tableRepository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa no encontrada"));

        if (!table.isActive()) {
            table.setActive(true);
            tableRepository.save(table);
        }

        tableService.scheduleTableDeactivation(table.getId(), 10);
        return ResponseEntity.ok("Mesa activada correctamente.");
    }

    @GetMapping("/tables/{tableNumber}/status")
    public ResponseEntity<?> getTableStatus(@PathVariable int tableNumber) {
        Tables table = tableRepository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa no encontrada"));

        Map<String, Object> response = new HashMap<>();
        response.put("tableNumber", table.getTableNumber());
        response.put("active", table.isActive());

        return ResponseEntity.ok(response);
    }

//    @PostMapping("/tables/pay")
//    public ResponseEntity<PaymentResponse> payForTable(@RequestBody OrderRequest request, @RequestHeader("Authorization") String jwt) throws Exception {
//
//        User user = userService.findUSerByJwtToken(jwt);
//        OrderDto order = orderService.createOrder(request, user);
//        PaymentResponse res = paymentService.createPaymentLink(order);
//
//
//
//
//        return ResponseEntity.ok("Pago completado y mesa cerrada");
//    }

    @PutMapping("/tables/{tableNumber}/assign")
    public ResponseEntity<?> assignTableToUser(@PathVariable int tableNumber, @RequestHeader("Authorization") String jwt
                                               ) throws Exception {
        Tables table = tableRepository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa no encontrada"));

        if (!table.isActive()) {
            return ResponseEntity.badRequest().body("La mesa no está activa.");
        }


        User user =  userService.findUSerByJwtToken(jwt);

        table.setUser(user);
        tableRepository.save(table);

        return ResponseEntity.ok("Mesa asignada al usuario correctamente.");
    }
}
