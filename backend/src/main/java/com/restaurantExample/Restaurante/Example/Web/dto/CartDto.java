package com.restaurantExample.Restaurante.Example.Web.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class CartDto implements Serializable {
    private Long id;
    private CustomerSimpleDto customer;
    private Long total;
    private List<CartItemDto> item;


    public CartDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CustomerSimpleDto getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerSimpleDto customer) {
        this.customer = customer;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }


    public List<CartItemDto> getItem() {
        return item;
    }

    public void setItem(List<CartItemDto> item) {
        this.item = item;
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, customer, total, item);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CartDto o = (CartDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(customer, o.customer) &&
                Objects.equals(total, o.total) &&
                Objects.equals(item, o.item);
    }


}
