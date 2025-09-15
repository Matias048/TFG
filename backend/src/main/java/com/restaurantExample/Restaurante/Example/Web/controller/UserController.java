package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.Exeptions.ResourceNotFoundException;
import com.restaurantExample.Restaurante.Example.Web.dto.ContactFormDto;
import com.restaurantExample.Restaurante.Example.Web.dto.UserDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.UserMapper;
import com.restaurantExample.Restaurante.Example.Web.response.MessageResponse;
import com.restaurantExample.Restaurante.Example.Web.service.ContactFormService;
import com.restaurantExample.Restaurante.Example.Web.service.UserService;
import com.restaurantExample.Restaurante.Example.Web.dto.PasswordEncoderDto;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ContactFormService contactFormService;

    @GetMapping("/profile")
    public ResponseEntity<UserDto> findByJwtToken(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED); // Si no hay usuario, 401
        }

        UserDto userDto=userMapper.toDto(user);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    @PutMapping("/profile")
    public ResponseEntity<UserDto> updateProfile(@RequestHeader("Authorization") String jwt, @RequestBody User userChanges) throws Exception {
        // Verificar que el token JWT sea válido
        User user = userService.findUSerByJwtToken(jwt);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado");
        }

        // Validar el correo si está siendo actualizado
        if (userChanges.getEmail() != null && !userChanges.getEmail().equals(user.getEmail())) {
            User existingUser = userRepository.findByEmail(userChanges.getEmail());
            if (existingUser != null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo ya está en uso");
            }
            if (!userChanges.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Formato de correo electrónico no válido");
            }
        }

        // Validar número de teléfono
        if (userChanges.getNumber() != null && userChanges.getNumber().length() != 9) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El número debe tener 9 dígitos");
        }

        // Actualizar los detalles del usuario si los cambios están presentes
        if (userChanges.getName() != null) {
            user.setName(userChanges.getName());
        }
        if (userChanges.getSecondName() != null) {
            user.setSecondName(userChanges.getSecondName());
        }
        if (userChanges.getNumber() != null) {
            user.setNumber(userChanges.getNumber());
        }
        if (userChanges.getEmail() != null) {
            user.setEmail(userChanges.getEmail());
        }

        // Guardar los cambios en la base de datos
        User saveUser = userRepository.save(user);

        return new ResponseEntity<>(userMapper.toDto(saveUser), HttpStatus.OK); // Devolver el usuario actualizado
    }

    @PutMapping("/change-password")
    public ResponseEntity<MessageResponse> changePassword(
            @RequestHeader("Authorization") String jwt,
            @RequestBody PasswordEncoderDto passwordDto
    ) throws Exception {
        User user = userService.findUSerByJwtToken(jwt);

        if (user == null) {
            return new ResponseEntity<>(createMessage("No autorizado"), HttpStatus.UNAUTHORIZED);
        }

        if (!passwordEncoder.matches(passwordDto.getOldPassword(), user.getPassword())) {
            return new ResponseEntity<>(createMessage("Contraseña actual incorrecta"), HttpStatus.BAD_REQUEST);
        }

        user.setPassword(passwordEncoder.encode(passwordDto.getNewPassword()));
        userRepository.save(user);

        return new ResponseEntity<>(createMessage("Contraseña actualizada correctamente"), HttpStatus.OK);
    }

    private MessageResponse createMessage(String text) {
        MessageResponse response = new MessageResponse();
        response.setMessage(text);
        return response;
    }


    @PostMapping("/contact-form")
    public ResponseEntity<MessageResponse> createContactForm(@RequestHeader("Authorization") String jwt, @RequestBody ContactFormDto contactFormDto) throws Exception {
        String contactForm = contactFormService.addForm(contactFormDto, jwt);
        return new ResponseEntity<>(new MessageResponse(contactForm), HttpStatus.OK);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<MessageResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(new MessageResponse(ex.getMessage()), HttpStatus.NOT_FOUND);
    }
}
