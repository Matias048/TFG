package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.OrderDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.OrderMapper;
import com.restaurantExample.Restaurante.Example.Web.model.*;
import com.restaurantExample.Restaurante.Example.Web.repository.*;
import com.restaurantExample.Restaurante.Example.Web.request.OrderRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private CartService cartService;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderMapper orderMapper;


    @Transactional
    @Override
    public OrderDto createOrder(OrderRequest order, User user) throws Exception{
        // Obtener la dirección de entrega del pedido
        // Buscar el restaurante asociado al pedido
        Restaurant restaurant=restaurantService.findRestaurantById(order.getRestaurantId());

        // Crear un nuevo pedido y asignar valores iniciales
        Order createdOrder = new Order();
        // Asigna el cliente
        createdOrder.setCustomer(user);
        // Fecha de creación
        createdOrder.setCreatedAt(new Date());
        // Estado inicial del pedido
        createdOrder.setOrderStatus("PENDING");
        // Dirección de entrega
        createdOrder.setDeliveryAddress(restaurant.getAddress());
        // Restaurante asociado
        createdOrder.setRestaurant(restaurant);

        // Guardar el pedido primero
        Order savedOrder = orderRepository.save(createdOrder);

        Cart cart = cartRepository.findByCustomerId(user.getId());
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cart.getItem()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setFood(cartItem.getFood());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setTotalPrice(cartItem.getTotalPrice());
            orderItem.setOrder(savedOrder);

            OrderItem savedItem = orderItemRepository.save(orderItem);
            orderItems.add(savedItem);
        }

        savedOrder.setItems(orderItems);
        savedOrder.setTotalItem(orderItems.size());
        savedOrder.setTotalPrice(cartService.calculateCartTotals(cart));
        savedOrder.setTotalAmount(cartService.calculateCartTotals(cart));
        Order finalOrder = orderRepository.save(savedOrder);

        restaurant.getOrders().add(finalOrder);




        return orderMapper.toDto(finalOrder);
    }

    @Override
    public Order updateOrder(Long orderId, String orderStatus) throws Exception {
        // Buscar el pedido por su ID
        Order order = findOrderById(orderId);

        // Verificar si el estado es válido antes de actualizarlo
        if(orderStatus.equals("OUT_FOR_DELIVERY") || orderStatus.equals("DELIVERED") || orderStatus.equals("COMPLETED") || orderStatus.equals("PENDING")) {
            // Actualizar estado
            order.setOrderStatus(orderStatus);
            // Guardar cambios
            return orderRepository.save(order);
        }throw new Exception ("Please select a valid order status"); // Si el estado no es válido, lanzar una excepción
    }

    @Override
    public void cancelOrder(Long orderId) throws Exception {
        // Buscar el pedido por su ID
        Order order = findOrderById(orderId);
        // Eliminar el pedido de la base de datos
        orderRepository.deleteById(orderId);
    }

    @Override
    public List<Order> getUsersOrder(Long userId) throws Exception {
        // Obtener y retornar los pedidos del usuario por su ID
        return orderRepository.findByCustomerId(userId);
    }

    @Override
    public List<Order> getRestaurantsOrder(Long restaurantId, String orderStatus) throws Exception {
        // Obtener los pedidos del restaurante por su ID
        List<Order> orders = orderRepository.findByRestaurantId(restaurantId);

        // Si se proporciona un estado, filtrar los pedidos
        if(orderStatus != null){
            orders = orders.stream().filter(order ->
                    order.getOrderStatus().equals(orderStatus)).collect(Collectors.toList());
        }
        // Retornar la lista de pedidos (filtrados o no)
        return orders;
    }

    @Override
    public Order findOrderById(Long orderId) throws Exception {
        // Buscar el pedido en la base de datos
        Optional<Order> order = orderRepository.findById(orderId);

        // Si no se encuentra, lanzar una excepción
        if(order.isEmpty()) {
            throw new Exception ("Order not found");
        }
        // Retornar el pedido encontrado
        return order.get();
    }
}
