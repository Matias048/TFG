package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.CartDto;
import com.restaurantExample.Restaurante.Example.Web.dto.CartItemDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.CartItemMapper;
import com.restaurantExample.Restaurante.Example.Web.mapper.CartMapper;
import com.restaurantExample.Restaurante.Example.Web.model.Cart;
import com.restaurantExample.Restaurante.Example.Web.model.CartItem;
import com.restaurantExample.Restaurante.Example.Web.model.Food;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.CartItemRepository;
import com.restaurantExample.Restaurante.Example.Web.repository.CartRepository;
import com.restaurantExample.Restaurante.Example.Web.request.AddCartItemRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private FoodService foodService;

    @Autowired
    private CartItemMapper cartItemMapper;

    @Autowired
    private CartMapper cartMapper;


    @Override
    public CartItemDto addItemToCart(AddCartItemRequest req, String jwt) throws Exception {
        // Obtiene el usuario autenticado a partir del token JWT
        User user = userService.findUSerByJwtToken(jwt);
        // Busca el alimento que se quiere agregar al carrito usando su ID
        Food food = foodService.findFoodById(req.getFoodId());
        // Obtiene el carrito del usuario a partir de su ID
        Cart cart = cartRepository.findByCustomerId(user.getId());


        // Recorre los ítems del carrito para verificar si el producto ya está en él
        for(CartItem cartItem: cart.getItem()){
            if(cartItem.getFood().equals(food)){
                // Si el producto ya existe en el carrito, actualiza la cantidad en lugar de duplicarlo
                int newquantity = cartItem.getQuantity() + req.getQuantity();
                return updateCartItemQuantity(cartItem.getId(), newquantity);
            }
        }

        // Si el producto no está en el carrito, crea un nuevo CartItem
        CartItem newCartItem = new CartItem();
        // Se agrega el alimento nuevo, al carrito
        newCartItem.setFood(food);
        // Se asocia el nuevo item con el cart del usuario
        newCartItem.setCart(cart);
        // Calcula el precio total
        newCartItem.setTotalPrice(req.getQuantity() * food.getPrice());

        newCartItem.setQuantity(req.getQuantity());
        // Guarda el nuevo ítem en la base de datos
        CartItem savedCartItem = cartItemRepository.save(newCartItem);



        // Agrega el nuevo ítem al carrito del usuario
        cart.getItem().add(savedCartItem);


        cart.setTotal(cart.getTotal() + req.getQuantity());

        // Devuelve el ítem agregado
        return cartItemMapper.toDto(savedCartItem);
    }



    //Buscar el ítem en la base de datos usando el ID que te pasan como parámetro. Si no lo encuentras, lanzas una excepción.
    //Obtener el ítem de la base de datos (si existe) y lo almacenas en una variable (item).
    //Actualizar la cantidad del ítem con el valor que te pasan como parámetro (quantity).
    //Recalcular el precio total del ítem según la nueva cantidad y el precio del alimento relacionado.
    //Guardar el ítem actualizado en la base de datos y devolverlo.
    @Override
    public CartItemDto updateCartItemQuantity(Long cartItemId, int quantity) throws Exception {
        // Busca el Item por su ID en la base de datos
        Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemId);

        //Comprobamos si el item esta vacio
        if(cartItemOptional.isEmpty()){
            throw new Exception("cartItem not found");
        }
        // Obtiene el ítem del carrito
        CartItem item = cartItemOptional.get();

        // Actualiza la cantidad y recalcula el precio total
        item.setQuantity(quantity);
        item.setTotalPrice((item.getFood().getPrice() * quantity));

        CartItem updatedItem = cartItemRepository.save(item);

        // Guarda los cambios y devuelve el ítem actualizado
        return cartItemMapper.toDto(updatedItem);
    }

    @Override
    public CartDto removeItemFromCart(Long cartItemId, String jwt) throws Exception {
        // Obtiene el usuario autenticado a partir del token JWT
        User user = userService.findUSerByJwtToken(jwt);

        // Busca el carrito del usuario en la base de datos
        Cart cart = cartRepository.findByCustomerId(user.getId());

        // Busca el ítem en la base de datos
        Optional <CartItem> cartItemOptional = cartItemRepository.findById(cartItemId);
        if(cartItemOptional.isEmpty()){
            throw new Exception("cartItem not found");
        }

        // Obtiene el ítem y lo elimina del carrito
        CartItem item = cartItemOptional.get();
        cart.getItem().remove(item);
        cartRepository.save(cart);

        // Guarda los cambios en la base de datos y devuelve el carrito actualizado
        return cartMapper.toDto(cart);
    }

    @Override
    public Long calculateCartTotals(Cart cart) throws Exception {
        //La L indica que el valor es un long literal
        Long total = 0L;

        // Recorre todos los ítems del carrito y suma sus precios totales
        for(CartItem cartItem: cart.getItem()){
            total += cartItem.getFood().getPrice() * cartItem.getQuantity();
        }

        // Devuelve el total calculado
        return total;
    }

    @Override
    public Cart findCartById(Long id) throws Exception {
        // Busca un carrito por su ID
        Optional<Cart> optionalCart = cartRepository.findById(id);
        if(optionalCart.isEmpty()){
            throw new Exception("cart not found");
        }
        // Devuelve el carrito encontrado
        return optionalCart.get();
    }

    @Override
    public CartDto findCartByUserId(Long userId) throws Exception {
        // Obtiene el usuario autenticado desde el JWT
        // User user = userService.findUSerByJwtToken(jwt);

        // Busca y devuelve el carrito asociado al usuario
        Cart cart = cartRepository.findByCustomerId(userId);
        cart.setTotal(calculateCartTotals(cart));
        cartRepository.save(cart);
        return cartMapper.toDto(cart);
    }

    @Override
    public CartDto clearCart(Long userId) throws Exception {
        // Obtiene el usuario autenticado a partir del JWT
        //  User user = userService.findUSerByJwtToken(userId);

       // Obtiene el carrito del usuario
        Cart cart = cartRepository.findByCustomerId(userId);

        // Elimina todos los ítems del carrito
        cart.getItem().clear();
        cartRepository.save(cart);



        // Guarda los cambios en la base de datos y devuelve el carrito vacío
        return cartMapper.toDto(cart);
    }

    @Override
    public Cart createCart(String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);
        Cart cart = cartRepository.findByCustomerId(user.getId());
        if(cart == null){
            cart = new Cart();
            cart.setCustomer(user);
            cart.setTotal(0L);
            cartRepository.save(cart);
        }
        return cart;
    }



}
