package com.restaurantExample.Restaurante.Example.Web.dto;

import com.restaurantExample.Restaurante.Example.Web.model.Allergen;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public class FoodDto implements Serializable {
    private Long id;
    private String name;
    private String description;
    private Long price;
    private BigDecimal rating;
    private CategoryDto foodCategory;
    private String image;

    public FoodDto(){}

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

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public CategoryDto getFoodCategory() {
        return foodCategory;
    }

    public void setFoodCategory(CategoryDto foodCategory) {
        this.foodCategory = foodCategory;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, price, rating, foodCategory, image);
    }



    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        FoodDto o = (FoodDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(name, o.name) &&
                Objects.equals(description, o.description) &&
                Objects.equals(price, o.price) &&
                Objects.equals(rating, o.rating) &&
                Objects.equals(foodCategory, o.foodCategory) &&
                Objects.equals(image, o.image);
    }
}
