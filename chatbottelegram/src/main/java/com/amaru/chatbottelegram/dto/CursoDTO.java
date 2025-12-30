package com.amaru.chatbottelegram.dto;


import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoDTO {
    private long id;
    private String nombre;
    private List<EstudianteDTO> estudiante;
    private List<CursoMateriaDTO> cursoMateria;
}