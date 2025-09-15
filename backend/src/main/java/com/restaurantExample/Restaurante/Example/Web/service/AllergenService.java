package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.model.Allergen;
import com.restaurantExample.Restaurante.Example.Web.repository.AllergenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AllergenService {

    @Autowired
    private AllergenRepository allergenRepository;

    // Crear un nuevo alérgeno
    public Allergen createAllergen(Allergen allergenRequest) {
        return allergenRepository.save(allergenRequest);
    }

    // Obtener todos los alérgenos
    public List<Allergen> getAllAllergens() {
        return allergenRepository.findAll();
    }

    // Obtener un alérgeno por ID
    public Allergen getAllergenById(Long id) {
        Optional<Allergen> allergen = allergenRepository.findById(id);
        if (allergen.isEmpty()) {
            throw new RuntimeException("Allergen not found with id " + id);
        }
        return allergen.get();
    }

    // Actualizar un alérgeno
    public Allergen updateAllergen(Long id, Allergen allergenRequest) {
        Allergen allergen = getAllergenById(id);
        allergen.setName(allergenRequest.getName());
        allergen.setDescription(allergenRequest.getDescription());
        return allergenRepository.save(allergen);
    }

    // Eliminar un alérgeno
    public void deleteAllergen(Long id) {
        Allergen allergen = getAllergenById(id);
        allergenRepository.delete(allergen);
    }
}
