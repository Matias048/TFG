package com.restaurantExample.Restaurante.Example.Web.repository;

import com.restaurantExample.Restaurante.Example.Web.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRespository extends JpaRepository<Address, Long> {
}
