package com.restaurantExample.Restaurante.Example.Web.mapper;

import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

@Component
public class ImageMapper {

    @Named("toBase64")
    public String toBase64(String imagePath) {
        try {
            if (imagePath == null) return null;
            Path path = Path.of(imagePath);
            byte[] bytes = Files.readAllBytes(path);
            return Base64.getEncoder().encodeToString(bytes);
        } catch (Exception e) {
            return null; // o imagen por defecto
        }
    }
}
