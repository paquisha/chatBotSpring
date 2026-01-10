package com.amaru.chatbottelegram.controller;

import com.amaru.chatbottelegram.dto.AuthResponseDTO;
import com.amaru.chatbottelegram.dto.LoginRequestDTO;
import com.amaru.chatbottelegram.dto.RegisterRequestDTO;
import com.amaru.chatbottelegram.exception.BadRequestException;
import com.amaru.chatbottelegram.model.Usuario;
import com.amaru.chatbottelegram.repository.UsuarioRepository;
import com.amaru.chatbottelegram.security.JwtTokenProvider;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * Controller para autenticación y registro de usuarios
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Endpoints para autenticación y registro")
public class AuthController {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(
            summary = "Login de usuario",
            description = "Autentica un usuario y devuelve un token JWT"
    )
    @ApiResponse(responseCode = "200", description = "Login exitoso")
    @ApiResponse(responseCode = "401", description = "Credenciales inválidas")
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        try {
            // Autenticar usuario
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            // Obtener usuario para extraer el rol
            Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new BadCredentialsException("Usuario no encontrado"));

            // Generar token JWT
            String token = tokenProvider.generateToken(usuario.getUsername(), usuario.getRole());

            // Construir respuesta
            AuthResponseDTO response = AuthResponseDTO.builder()
                    .token(token)
                    .type("Bearer")
                    .username(usuario.getUsername())
                    .role(usuario.getRole())
                    .build();

            return ResponseEntity.ok(response);
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(
            summary = "Registro de nuevo usuario",
            description = "Registra un nuevo usuario en el sistema"
    )
    @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o usuario ya existe")
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request) {
        // Verificar si el usuario ya existe
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("El username ya está en uso");
        }

        // Crear nuevo usuario
        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole().toUpperCase())
                .enabled(true)
                .build();

        // Guardar usuario
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // Generar token JWT
        String token = tokenProvider.generateToken(usuarioGuardado.getUsername(), usuarioGuardado.getRole());

        // Construir respuesta
        AuthResponseDTO response = AuthResponseDTO.builder()
                .token(token)
                .type("Bearer")
                .username(usuarioGuardado.getUsername())
                .role(usuarioGuardado.getRole())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

