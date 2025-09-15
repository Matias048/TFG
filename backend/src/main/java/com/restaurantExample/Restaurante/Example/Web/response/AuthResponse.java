package com.restaurantExample.Restaurante.Example.Web.response;

import com.restaurantExample.Restaurante.Example.Web.model.USER_ROLE;
import lombok.Data;

@Data
public class AuthResponse {

    private String jwt;
    private String message;
    private USER_ROLE role;

    // Constructor que acepta los 3 parámetros (jwt, mensaje, rol)
    public AuthResponse(String message, String jwt, USER_ROLE role) {
        this.jwt = jwt;
        this.message = message;
        this.role = role;
    }

    // Constructor por defecto
    public AuthResponse() {}

    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public USER_ROLE getRole() {
        return role;
    }

    public void setRole(USER_ROLE role) {
        this.role = role;
    }
}
