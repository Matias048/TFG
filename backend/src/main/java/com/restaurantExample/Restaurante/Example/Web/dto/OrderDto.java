package com.restaurantExample.Restaurante.Example.Web.dto;

import com.restaurantExample.Restaurante.Example.Web.model.Food;
import com.restaurantExample.Restaurante.Example.Web.model.OrderItem;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class OrderDto implements Serializable {
    private Long id;
    private List<OrderItemDto> items;
    private int totalItem;
    private Long totalPrice;
    private TableRequest tableNumber;

    public OrderDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<OrderItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }

    public int getTotalItem() {
        return totalItem;
    }

    public void setTotalItem(int totalItem) {
        this.totalItem = totalItem;
    }

    public Long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public TableRequest getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(TableRequest tableNumber) {
        this.tableNumber = tableNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, items, totalItem, totalPrice);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderDto o = (OrderDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(items, o.items) &&
                Objects.equals(totalItem, o.totalItem) &&
                Objects.equals(totalPrice, o.totalPrice);
    }
}
