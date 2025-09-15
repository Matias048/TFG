package com.restaurantExample.Restaurante.Example.Web.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class UserDto implements Serializable {
    private Long id;
    private String name;
    private String secondName;
    private String email;
    private String number;
    private List<OrderDto> orders;

    public UserDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<OrderDto> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderDto> orders) {
        this.orders = orders;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, secondName, email, number, orders);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UserDto o = (UserDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(name, o.name) &&
                Objects.equals(secondName, o.secondName) &&
                Objects.equals(email, o.email) &&
                Objects.equals(number, o.number) &&
                Objects.equals(orders, o.orders);
    }

}
