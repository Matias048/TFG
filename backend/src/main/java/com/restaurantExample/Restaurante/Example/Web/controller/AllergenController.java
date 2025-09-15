package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.model.Allergen;
import com.restaurantExample.Restaurante.Example.Web.service.AllergenService;
import com.restaurantExample.Restaurante.Example.Web.response.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/allergen")
public class AllergenController {

    @Autowired
    private AllergenService allergenService;

    // Crear un nuevo alérgeno
    @PostMapping("/create")
    public ResponseEntity<Allergen> createAllergen(@RequestBody Allergen allergenRequest) {
        Allergen allergen = allergenService.createAllergen(allergenRequest);
        return new ResponseEntity<>(allergen, HttpStatus.CREATED);
    }

    // Obtener todos los alérgenos
    @GetMapping("/all")
    public ResponseEntity<List<Allergen>> getAllAllergens() {
        List<Allergen> allergens = allergenService.getAllAllergens();
        return new ResponseEntity<>(allergens, HttpStatus.OK);
    }

    // Obtener un alérgeno por ID
    @GetMapping("/{id}")
    public ResponseEntity<Allergen> getAllergenById(@PathVariable Long id) {
        Allergen allergen = allergenService.getAllergenById(id);
        return new ResponseEntity<>(allergen, HttpStatus.OK);
    }

    // Actualizar un alérgeno
    @PutMapping("/{id}")
    public ResponseEntity<Allergen> updateAllergen(@PathVariable Long id, @RequestBody Allergen allergenRequest) {
        Allergen updatedAllergen = allergenService.updateAllergen(id, allergenRequest);
        return new ResponseEntity<>(updatedAllergen, HttpStatus.OK);
    }

    // Eliminar un alérgeno
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteAllergen(@PathVariable Long id) {
        allergenService.deleteAllergen(id);
        MessageResponse response = new MessageResponse();
        response.setMessage("Allergen deleted successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
