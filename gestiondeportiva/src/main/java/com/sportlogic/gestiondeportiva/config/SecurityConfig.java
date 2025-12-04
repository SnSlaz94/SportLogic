package com.sportlogic.gestiondeportiva.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity


public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Deshabilitar CSRF (necesario en APIs REST donde no se usa el navegador)
            .csrf(csrf -> csrf.disable()) 
            
            // 2. Configurar la gestión de sesiones como STATELESS (para tokens JWT/API Key)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) 
            
            // 3. Definir reglas de autorización para las peticiones HTTP
            .authorizeHttpRequests(auth -> auth
                // Endpoint para el login/registro (Público)
                .requestMatchers("/api/auth/**").permitAll() 
                
                // Endpoints que requieren roles específicos (Autorización basada en ROLES)
                .requestMatchers("/api/directivo/**").hasRole("DIRECTIVO")
                .requestMatchers("/api/entrenador/**").hasAnyRole("DIRECTIVO", "ENTRENADOR")
                .requestMatchers("/api/medico/**").hasAnyRole("DIRECTIVO", "MEDICO")
                .requestMatchers("/api/deportista/**").hasAnyRole("DIRECTIVO", "ENTRENADOR", "MEDICO", "DEPORTISTA")
                
                // Cualquier otra solicitud requiere autenticación
                .anyRequest().authenticated()
            )
            // 4. Usar autenticación Basic HTTP (Temporal, se recomienda reemplazar con JWT)
            .httpBasic(); 

        return http.build();
   }

   @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();

    }
}
