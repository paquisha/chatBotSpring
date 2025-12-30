package com.amaru.chatbottelegram.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TutorDTO {
    private long id;
    private String nombre;
    private MateriaDTO materia;
    private List<HorarioDTO> horarios;
    private List<TutoriaDTO> tutorias;
}