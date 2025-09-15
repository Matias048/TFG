package com.restaurantExample.Restaurante.Example.Web.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;

//función principal: generar y validar tokens JWT para autenticar usuarios.
@Service
public class JwtProvider {

    private SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes());

    //Clase para generar el Token
    public String generateToken(Authentication auth) {
        //Obtiene los roles/permisos del usuario  y almacenarlos dentro del JWT.
        Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
        //Convierte la lista de roles a una cadena
        String roles = populateAuthorities(authorities);

        String jwt = Jwts.builder().setIssuedAt(new Date()) //Fecha de creación del token.
                .setExpiration((new Date(new Date().getTime() + 86400000))) // Expira en 1 día
                .claim("email", auth.getName()) // Agrega el email del usuario
                .claim("authorities", roles) // Agrega los roles/autorizaciones
                .signWith(key) // Firma con la clave secreta
                .compact();
        return jwt;
    }

    public String getEmailFromJwtToken(String jwt) {
        jwt = jwt.substring(7);
        Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(jwt).getBody();
        String email = String.valueOf(claims.get("email"));
        return email;
    }

    //Metodo para convertir roles en una cadena
    private String populateAuthorities(Collection<? extends GrantedAuthority> authorities) {
        //Se usa un Set<String> en lugar de List<String> para evitar duplicados.
        Set<String> auths = new HashSet<>();

        // Se recorren las autoridades y se extraen los nombres de los roles
        for(GrantedAuthority authority:authorities){
            auths.add(authority.getAuthority());
        }
        // Se convierte la lista en una sola cadena de texto separada por comas
        return String.join(",", auths);
    }
}
