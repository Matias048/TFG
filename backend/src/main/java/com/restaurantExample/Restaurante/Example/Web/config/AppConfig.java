package com.restaurantExample.Restaurante.Example.Web.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Arrays;
import java.util.Collections;

@Configuration
@EnableWebSecurity
public class AppConfig {
    @Bean // Define un `SecurityFilterChain` que configura la seguridad en la aplicación
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Configura la gestión de sesiones para que la aplicación sea completamente stateless (sin sesiones).
        // Esto es ideal para APIs REST donde se usa autenticación basada en tokens (como JWT).
        http.sessionManagement(managment -> managment.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Configuración de autorización de peticiones HTTP
                .authorizeHttpRequests(Authorize -> Authorize
                        // Solo los usuarios con rol "RESTAURANT_OWNER" o "ADMIN" pueden acceder a rutas que empiecen con "/api/admin/**"
                        .requestMatchers("/api/admin/**").hasAnyRole("RESTAURANT_OWNER", "ADMIN")
                        // Cualquier usuario autenticado puede acceder a rutas que empiecen con "/api/**"
                        .requestMatchers("/api/**").authenticated()
                        // Cualquier otra petición (rutas no especificadas) se permite a todos los usuarios (incluso sin autenticación)
                        //Esto es para la gente que no esta autenticada en la web como por ejemplo si visitaras la web por primera vez
                        .anyRequest().permitAll()
                )
                // Agrega un filtro personalizado (JwtTokenValidator) antes del `BasicAuthenticationFilter`.
                // Esto significa que el filtro de validación de JWT se ejecutará antes de la autenticación básica.
                .addFilterBefore(new JwtTokenValidator(), BasicAuthenticationFilter.class)

                // Deshabilita la protección CSRF, ya que en APIs REST normalmente no es necesaria.
                .csrf(csrf -> csrf.disable())

                // Habilita y configura CORS para permitir solicitudes desde dominios específicos.
                .cors(cors -> cors.configurationSource(corsConfigurationSource()));
        return http.build();
    }

    /**
     * Configuración de CORS (Cross-Origin Resource Sharing).
     * Esto permite que la API acepte peticiones desde otros dominios (Frontend en Angular).
     */
    private CorsConfigurationSource corsConfigurationSource() {
        return new CorsConfigurationSource() {
            @Override
            public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                CorsConfiguration cfg = new CorsConfiguration();

                // Lista de orígenes permitidos (solo "http://localhost:4200" en este caso)
                cfg.setAllowedOrigins(Arrays.asList(
                        "http://localhost:4200"
                ));

                // Permitir cualquier metodo HTTP (GET, POST, PUT, DELETE, etc.)
                cfg.setAllowedMethods(Collections.singletonList("*"));
                // Permitir el uso de credenciales (cookies, autorizaciones, etc.)
                cfg.setAllowCredentials(true);
                // Permitir cualquier cabecera en la solicitud
                cfg.setAllowedHeaders(Collections.singletonList("*"));
                // Exponer la cabecera "Authorization" en las respuestas (para manejar tokens JWT)
                cfg.setExposedHeaders(Arrays.asList("Authorization"));
                // Definir el tiempo máximo de cacheo de las configuraciones CORS en 3600 segundos (1 hora)
                cfg.setMaxAge(3600L);
                return cfg;
            }
        };
    }

    /**
     * Bean para codificar contraseñas con BCrypt.
     * Se usa para almacenar contraseñas de manera segura en la base de datos.
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Usa BCrypt para cifrar contraseñas
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
