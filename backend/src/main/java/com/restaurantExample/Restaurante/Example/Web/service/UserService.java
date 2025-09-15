package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormDto;
import com.restaurantExample.Restaurante.Example.Web.model.User;

public interface UserService {
    public User findUSerByJwtToken(String jwt) throws Exception;
    public User findUserByEmail(String email) throws Exception;

}
