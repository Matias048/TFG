package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.CartDto;
import com.restaurantExample.Restaurante.Example.Web.dto.CartItemDto;
import com.restaurantExample.Restaurante.Example.Web.model.Cart;
import com.restaurantExample.Restaurante.Example.Web.model.CartItem;
import com.restaurantExample.Restaurante.Example.Web.request.AddCartItemRequest;

public interface CartService {
    public CartItemDto addItemToCart(AddCartItemRequest req, String jwt) throws Exception;

    public CartItemDto updateCartItemQuantity(Long cartItemId, int quantity)throws Exception;

    public CartDto removeItemFromCart(Long cartItemId, String jwt)throws Exception;

    public Long calculateCartTotals(Cart cart) throws Exception;

    public Cart findCartById(Long id)throws Exception;

    public CartDto findCartByUserId(Long userId)throws Exception;

    public CartDto clearCart(Long userId)throws Exception;

    Cart createCart(String jwt) throws Exception;
}
