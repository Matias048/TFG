package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.dto.CartDto;
import com.restaurantExample.Restaurante.Example.Web.dto.CartItemDto;
import com.restaurantExample.Restaurante.Example.Web.service.CartService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.model.Cart;

import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.request.AddCartItemRequest;
import com.restaurantExample.Restaurante.Example.Web.request.UpdateCartItemRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CartController {
    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    // Agregar producto al carrito
    @PutMapping("/cart/add")
    public ResponseEntity<CartItemDto> addItemToCart(@RequestBody AddCartItemRequest req, @RequestHeader("Authorization") String jwt) {
        try {
            // Validación de datos de entrada
            if (req.getQuantity() <= 0) {
                return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
            }

            CartItemDto cartItem = cartService.addItemToCart(req, jwt);

            return new ResponseEntity<>(cartItem, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Actualizar cantidad del producto en el carrito
    @PutMapping("/cart-item/update")
    public ResponseEntity<CartItemDto> updateCartItemQuantity(@RequestBody UpdateCartItemRequest req, @RequestHeader("Authorization") String jwt) {
        try {
            if (req.getQuantity() < 0) {
                return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
            }

            CartItemDto cartItem = cartService.updateCartItemQuantity(req.getCartItemId(), req.getQuantity());
            return new ResponseEntity<>(cartItem, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Eliminar un producto del carrito
    @DeleteMapping("/cart-item/{id}/remove")
    public ResponseEntity<CartDto> removeCartItem(@PathVariable Long id, @RequestHeader("Authorization") String jwt) {
        try {
            CartDto cart = cartService.removeItemFromCart(id, jwt);
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }


    @PutMapping("/cart/clear")
    public ResponseEntity<CartDto> clearCart(@RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.findUSerByJwtToken(jwt);
            CartDto cart = cartService.clearCart(user.getId());
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Obtener el carrito de un usuario
    @GetMapping("/cart")
    public ResponseEntity<CartDto> findUserCart(@RequestHeader("Authorization") String jwt) {
        try {
            User user = userService.findUSerByJwtToken(jwt);
            CartDto cart = cartService.findCartByUserId(user.getId());
            return new ResponseEntity<>(cart, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
}
