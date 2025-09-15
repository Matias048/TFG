package com.restaurantExample.Restaurante.Example.Web.repository;

import com.restaurantExample.Restaurante.Example.Web.model.Allergen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AllergenRepository extends JpaRepository<Allergen, Long> {
}
