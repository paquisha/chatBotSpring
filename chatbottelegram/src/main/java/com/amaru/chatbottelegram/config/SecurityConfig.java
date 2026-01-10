package com.amaru.chatbottelegram.config;

import com.amaru.chatbottelegram.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuración de seguridad de Spring Security con JWT
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Deshabilitado para APIs REST stateless
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Permitir acceso público a endpoints de autenticación
                .requestMatchers("/api/auth/**").permitAll()
                
                // Permitir acceso público a Swagger en desarrollo
                // En producción, cambiar a: .hasRole("ADMIN")
                .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/api-docs/**").permitAll()
                
                // Proteger endpoints de creación/modificación de actividades
                .requestMatchers("/api/actividades").hasAnyRole("TUTOR", "ADMIN")
                .requestMatchers("/api/actividades/**").hasAnyRole("TUTOR", "ADMIN")
                
                // Proteger endpoints de creación/modificación de tutorías
                .requestMatchers("/api/tutorias").hasAnyRole("ESTUDIANTE", "ADMIN")
                .requestMatchers("/api/tutorias/**").hasAnyRole("ESTUDIANTE", "ADMIN")
                
                // Permitir lectura de actividades a todos los autenticados
                .requestMatchers("/api/actividades/materia/**").authenticated()
                .requestMatchers("/api/actividades/{id}").authenticated()
                
                // Permitir lectura de materias y horarios a usuarios autenticados
                .requestMatchers("/api/materias/**").hasAnyRole("ESTUDIANTE", "TUTOR", "ADMIN")
                .requestMatchers("/api/horarios/**").hasAnyRole("ESTUDIANTE", "TUTOR", "ADMIN")
                
                // Endpoints de estudiantes
                .requestMatchers("/api/estudiantes/**").hasAnyRole("ESTUDIANTE", "ADMIN")
                
                // Todo lo demás requiere autenticación
                .anyRequest().authenticated()
            );
        
        // Agregar filtro JWT antes del filtro de autenticación de usuario
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}