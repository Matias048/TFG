package com.restaurantExample.Restaurante.Example.Web.controller;

import com.restaurantExample.Restaurante.Example.Web.service.CustomerUserDetailsService;
import com.restaurantExample.Restaurante.Example.Web.config.JwtProvider;
import com.restaurantExample.Restaurante.Example.Web.dto.SignUpDto;
import com.restaurantExample.Restaurante.Example.Web.model.Cart;
import com.restaurantExample.Restaurante.Example.Web.model.USER_ROLE;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.CartRepository;
import com.restaurantExample.Restaurante.Example.Web.repository.UserRepository;
import com.restaurantExample.Restaurante.Example.Web.request.LoginRequest;
import com.restaurantExample.Restaurante.Example.Web.response.AuthResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtProvider jwtProvider;

    @Autowired
    private CustomerUserDetailsService customerUserDetailsService;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUserHandler(@Valid @RequestBody SignUpDto user) throws Exception {
        // Validación y creación de usuario

        User isEmailExist = userRepository.findByEmail(user.getEmail());
        if (isEmailExist != null) {
            throw new Exception("Email already used in another account");
        }

        User createdUser = new User();
        createdUser.setName(user.getName());
        createdUser.setSecondName(user.getSecondName());
        createdUser.setEmail(user.getEmail());
        createdUser.setNumber(user.getNumber());
        if(user.getRole() == null){
            createdUser.setRole(USER_ROLE.ROLE_CUSTOMER);
        }else{
            createdUser.setRole(user.getRole());
        }

        createdUser.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = userRepository.save(createdUser);

        if (USER_ROLE.ROLE_CUSTOMER.equals(createdUser.getRole())) {
            Cart cart = new Cart();
            cart.setTotal(0L);
            cart.setCustomer(savedUser);
            cartRepository.save(cart);
        }

        Authentication authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("Registered successfully");
        authResponse.setRole(savedUser.getRole());

        return new ResponseEntity<>(authResponse, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> signInHandler(@RequestBody @Valid LoginRequest req) {
        // Extraemos la información del request
        String username = req.getEmail();
        String password = req.getPassword();

        try {
            // Spring Security se encarga de autenticar las credenciales
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            // Obtener el rol del usuario
            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
            String role = authorities.isEmpty() ? null : authorities.iterator().next().getAuthority();

            // Generar el token JWT
            String jwt = jwtProvider.generateToken(authentication);

            AuthResponse authResponse = new AuthResponse();
            authResponse.setJwt(jwt);
            authResponse.setMessage("Log in successfully");
            authResponse.setRole(USER_ROLE.valueOf(role));



            return new ResponseEntity<>(authResponse, HttpStatus.OK);
        } catch (BadCredentialsException e) {
            // Si las credenciales son incorrectas, retornamos un 401 Unauthorized
            return new ResponseEntity<>(new AuthResponse("Invalid credentials", null, null), HttpStatus.UNAUTHORIZED);
        }
    }
}
