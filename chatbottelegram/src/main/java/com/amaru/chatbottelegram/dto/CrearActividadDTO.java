package com.amaru.chatbottelegram.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearActividadDTO {
    private String nombre;
    private String descripcion;
    private Long materiaId;
    private List<CrearRecursoDTO> recursos;
}

