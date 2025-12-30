package com.amaru.chatbottelegram.dto;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TutoriaDTO {
    private long id;
    private EstudianteDTO estudiante;
    private TutorDTO tutor;
    private MateriaDTO materia;
    private HorarioDTO horario;
    private LocalDate fechaCreacion;
}