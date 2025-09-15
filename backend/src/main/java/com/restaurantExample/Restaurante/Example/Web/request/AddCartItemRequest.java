package com.restaurantExample.Restaurante.Example.Web.request;



import java.io.Serializable;

public class AddCartItemRequest implements Serializable {
    private  Long foodId;
    private int quantity;

    public Long getFoodId() {
        return foodId;
    }

    public void setFoodId(Long foodId) {
        this.foodId = foodId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
