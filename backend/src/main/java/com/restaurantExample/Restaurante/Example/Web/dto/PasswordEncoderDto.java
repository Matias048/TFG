package com.restaurantExample.Restaurante.Example.Web.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PasswordEncoderDto {
    private String oldPassword;
    private String newPassword;

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
