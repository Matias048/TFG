package com.restaurantExample.Restaurante.Example.Web.dto;

import com.restaurantExample.Restaurante.Example.Web.model.Address;
import com.restaurantExample.Restaurante.Example.Web.model.ContactInformation;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class RestaurantCompleteDto implements Serializable {
    private Long id;
    private String name;
    private String description;
    private Address address;
    private ContactInformation contactInformation;
    private List<OrderDto> orders;

    public RestaurantCompleteDto() {}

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public ContactInformation getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(ContactInformation contactInformation) {
        this.contactInformation = contactInformation;
    }

    public List<OrderDto> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderDto> orders) {
        this.orders = orders;
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, address, contactInformation, orders);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RestaurantCompleteDto o = (RestaurantCompleteDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(name, o.name) &&
                Objects.equals(description, o.description) &&
                Objects.equals(address, o.address) &&
                Objects.equals(contactInformation, o.contactInformation) &&
                Objects.equals(orders, o.orders);
    }
}
