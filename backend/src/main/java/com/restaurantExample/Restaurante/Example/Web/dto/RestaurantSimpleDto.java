package com.restaurantExample.Restaurante.Example.Web.dto;


import java.io.Serializable;
import java.util.Objects;

public class RestaurantSimpleDto implements Serializable {
    private Long id;
    private String name;

    public RestaurantSimpleDto() {}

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

    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RestaurantSimpleDto o = (RestaurantSimpleDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(name, o.name);

    }

}
