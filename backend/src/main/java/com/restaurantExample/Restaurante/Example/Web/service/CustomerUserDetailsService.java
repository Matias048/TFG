package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.model.USER_ROLE;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//UserDetailsService: es una interfaz de Spring Security usada para cargar
//detalles de usuario (como nombre de usuario y contraseña) desde una base de datos u otra fuente.
@Service
public class CustomerUserDetailsService implements UserDetailsService {
    //Este decorador se usa para inyectar las dependencias automaticamente.
    //En este caso se inyecta userRepository para no tener que instanciarla con el new

    @Autowired
    private UserRepository userRepository;

    //Este metodo es el núcleo de autenticación en Spring Security.
    //Recibe un username (en este caso, es un correo electrónico) e intenta recuperar al usuario de la base de datos.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);
        if(user == null) {
            throw new UsernameNotFoundException("User not found with the email: "+username);
        }

        //user.getRole() obtiene el rol del usuario desde la base de datos.
        USER_ROLE role = user.getRole();

        //GrantedAuthority representa los permisos del usuario en Spring Security.
        //Se crea una lista authorities y se agrega el rol del usuario como una autoridad (permiso).
        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(role.toString()));

        //Retorna un objeto UserDetails para que Spring Security lo use en la autenticación.
        return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), authorities);
    }
}
