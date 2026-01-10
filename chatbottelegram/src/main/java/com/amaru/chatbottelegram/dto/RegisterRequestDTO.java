package com.amaru.chatbottelegram.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {
    
    @NotBlank(message = "El username es obligatorio")
    private String username;
    
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
    
    @NotBlank(message = "El rol es obligatorio")
    @Pattern(regexp = "ESTUDIANTE|TUTOR|ADMIN", message = "El rol debe ser ESTUDIANTE, TUTOR o ADMIN")
    private String role;
}