package com.restaurantExample.Restaurante.Example.Web.dto;

import com.restaurantExample.Restaurante.Example.Web.model.USER_ROLE;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.AssertTrue;
import lombok.Data;

@Data
public class SignUpDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Second name is required")
    private String secondName;

    @Email(message = "Email format is invalid")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min = 9, max = 9, message = "Phone number must be 9 digits")
    private String number;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Password confirmation is required")
    private String passwordConfirmation;

    private USER_ROLE role;

    // Validación para verificar que las contraseñas coinciden
    @AssertTrue(message = "Passwords do not match")
    public boolean isPasswordValid() {
        return password != null && password.equals(passwordConfirmation);
    }

    public @NotBlank(message = "Name is required") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Name is required") String name) {
        this.name = name;
    }

    public @NotBlank(message = "Second name is required") String getSecondName() {
        return secondName;
    }

    public void setSecondName(@NotBlank(message = "Second name is required") String secondName) {
        this.secondName = secondName;
    }

    public @Email(message = "Email format is invalid") @NotBlank(message = "Email is required") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Email format is invalid") @NotBlank(message = "Email is required") String email) {
        this.email = email;
    }

    public @Size(min = 9, max = 9, message = "Phone number must be 9 digits") String getNumber() {
        return number;
    }

    public void setNumber(@Size(min = 9, max = 9, message = "Phone number must be 9 digits") String number) {
        this.number = number;
    }

    public @NotBlank(message = "Password is required") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "Password is required") String password) {
        this.password = password;
    }

    public @NotBlank(message = "Password confirmation is required") String getPasswordConfirmation() {
        return passwordConfirmation;
    }

    public void setPasswordConfirmation(@NotBlank(message = "Password confirmation is required") String passwordConfirmation) {
        this.passwordConfirmation = passwordConfirmation;
    }

    public USER_ROLE getRole() {
        return role;
    }

    public void setRole(USER_ROLE role) {
        this.role = role;
    }
}
