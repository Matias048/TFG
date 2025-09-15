package com.restaurantExample.Restaurante.Example.Web.dto;

import java.io.Serializable;
import java.util.Objects;

public class OrderItemDto implements Serializable {
    private Long id;
    private FoodDto food;
    private int quantity;
    private Long totalPrice;

    public OrderItemDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FoodDto getFood() {
        return food;
    }

    public void setFood(FoodDto food) {
        this.food = food;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Long totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, food, quantity, totalPrice);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderItemDto o = (OrderItemDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(food, o.food) &&
                Objects.equals(quantity, o.quantity) &&
                Objects.equals(totalPrice, o.totalPrice);
    }


}
