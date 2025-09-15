package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.OrderDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.OrderMapper;
import com.restaurantExample.Restaurante.Example.Web.model.Order;
import com.restaurantExample.Restaurante.Example.Web.repository.OrderRepository;
import com.restaurantExample.Restaurante.Example.Web.response.PaymentResponse;
import com.stripe.Stripe;

import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymenServiceImpl implements PaymentService{
    private OrderMapper orderMapper;
    private OrderService orderService;

    @Value("${stripe.api.key}")
    private String stripeSecretKey;

    private OrderRepository orderRepository;

    @Autowired
    public PaymenServiceImpl(OrderMapper orderMapper, OrderRepository orderRepository,OrderService orderService) {
        this.orderMapper = orderMapper;
        this.orderRepository = orderRepository;
        this.orderService = orderService;
    }

    @Override
    public PaymentResponse createPaymentLink(OrderDto order) throws Exception {
        Order order1 = orderMapper.toEntity(order);

        Stripe.apiKey= stripeSecretKey;
        SessionCreateParams params = SessionCreateParams.builder().addPaymentMethodType(
                SessionCreateParams.
                PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:4200/payment-success/" + order1.getId())
                .setCancelUrl("http://localhost:4200/payment-fail")
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setQuantity(1L).setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                                .setCurrency("eur")
                                .setUnitAmount((Long) order1.getTotalPrice() * 100)
                                .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                        .setName("Wook My Noodles")
                                        .build())
                                .build()
                        ).build()

                ).build();

        Session session = Session.create(params);
        PaymentResponse res = new PaymentResponse();
        res.setPayment_url(session.getUrl());


        return res;
    }
}
