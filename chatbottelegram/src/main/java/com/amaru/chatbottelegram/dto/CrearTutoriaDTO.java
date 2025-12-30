package com.amaru.chatbottelegram.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearTutoriaDTO {
    @NotBlank(message = "La cédula es obligatoria")
    @Size(min = 5, message = "La cédula debe tener al menos 5 caracteres")
    private String cedula;

    @NotNull(message = "El ID de materia es obligatorio")
    @Positive(message = "El ID de materia debe ser un número positivo")
    private Long materiaId;

    @NotNull(message = "El ID de horario es obligatorio")
    @Positive(message = "El ID de horario debe ser un número positivo")
    private Long horarioId;
}