package com.amaru.chatbottelegram.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActividadDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private MateriaDTO materia;
    private List<RecursoDTO> recursos;
}

