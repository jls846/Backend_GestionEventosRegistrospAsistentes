package com.gestion_eventos.gestion_ventos_registro_asistentes.confing;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Deshabilitar CSRF para poder hacer POST/PUT/DELETE desde Postman sin tokens
            .csrf(csrf -> csrf.disable())
            
            // 2. Configurar permisos de rutas
            .authorizeHttpRequests(auth -> auth
                // Permitir acceso total a la consola de Swagger y OpenAPI
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                
                // Permitir acceso a tus endpoints de prueba (ajusta las rutas según tus Controllers)
                .requestMatchers("/api/usuarios/**", "/api/eventos/**", "/api/roles/**").permitAll()
                
                // Cualquier otra petición requiere autenticación
                .anyRequest().authenticated()
            )
            
            // 3. Habilitar autenticación básica (para cuando quieras probar con usuario/password)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}