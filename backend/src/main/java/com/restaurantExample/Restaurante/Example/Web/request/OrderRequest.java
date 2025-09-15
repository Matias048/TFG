package com.restaurantExample.Restaurante.Example.Web.request;

import com.restaurantExample.Restaurante.Example.Web.model.Address;

import java.io.Serializable;

public class OrderRequest implements Serializable {
    private Long restaurantId;

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }


}
