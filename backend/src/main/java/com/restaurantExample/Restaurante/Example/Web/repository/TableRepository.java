package com.restaurantExample.Restaurante.Example.Web.repository;

import com.restaurantExample.Restaurante.Example.Web.model.Tables;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TableRepository extends JpaRepository<Tables, Long> {
    Optional<Tables> findByTableNumber(int tableNumber);
}
