package com.restaurantExample.Restaurante.Example.Web.request;

import com.restaurantExample.Restaurante.Example.Web.model.Allergen;  // Asegúrate de importar la clase Allergen
import com.restaurantExample.Restaurante.Example.Web.model.Category;
import com.restaurantExample.Restaurante.Example.Web.model.IngredientsItem;
import java.math.BigDecimal;
import java.util.List;

public class CreateFoodRequest {
    private String name;
    private String description;
    private Long price;
    private Category category;
    private String image;
    private Long restaurantId;
    private List<IngredientsItem> ingredients;
    private BigDecimal rating;  // Añadido campo rating
    private List<Allergen> allergens;  // Nuevo campo para los alérgenos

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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public List<IngredientsItem> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<IngredientsItem> ingredients) {
        this.ingredients = ingredients;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public List<Allergen> getAllergens() {
        return allergens;
    }

    public void setAllergens(List<Allergen> allergens) {
        this.allergens = allergens;
    }
}
