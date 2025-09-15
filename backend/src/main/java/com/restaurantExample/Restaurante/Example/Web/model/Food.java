package com.restaurantExample.Restaurante.Example.Web.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private String description;

    private Long price;

    @Temporal(TemporalType.TIMESTAMP)
    private Date creationDate;

    @Column(precision = 2, scale = 1)
    @DecimalMin("0.0")
    @DecimalMax("5.0")
    private BigDecimal rating = BigDecimal.valueOf(0.0);

    private boolean available;

    @ManyToOne
    private Category foodCategory;

    @ManyToOne
    private Restaurant restaurant;

    @ManyToMany
    @JoinTable(
            name = "food_allergen",
            joinColumns = @JoinColumn(name = "food_id"),
            inverseJoinColumns = @JoinColumn(name = "allergen_id")
    )
    private List<Allergen> allergens = new ArrayList<>();  // Relación con los alérgenos

    @ManyToMany
    private List<IngredientsItem> ingredients = new ArrayList<>();


    @Column(length = 10000)
    private String image;

    // Getters y setters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Long getPrice() {
        return price;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public boolean isAvailable() {
        return available;
    }

    public Category getFoodCategory() {
        return foodCategory;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public List<IngredientsItem> getIngredients() {
        return ingredients;
    }

    public List<Allergen> getAllergens() {
        return allergens;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setFoodCategory(Category foodCategory) {
        this.foodCategory = foodCategory;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public void setIngredients(List<IngredientsItem> ingredients) {
        this.ingredients = ingredients;
    }

    public void setAllergens(List<Allergen> allergens) {
        this.allergens = allergens;
    }


}
