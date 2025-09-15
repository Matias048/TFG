package com.restaurantExample.Restaurante.Example.Web.model;

import jakarta.persistence.*;

@Entity
public class Allergen {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;  // Nombre del alérgeno (por ejemplo, "Gluten", "Lactosa")
    private String description;  // Descripción opcional

    // Getters and setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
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
}
