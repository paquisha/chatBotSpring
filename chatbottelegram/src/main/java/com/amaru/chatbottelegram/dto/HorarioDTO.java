package com.amaru.chatbottelegram.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HorarioDTO {
    private long id;
    private TutorDTO tutor;
    private String diaSemana;
    private String horaInicio;
    private String horaFin;
    private boolean disponible = true;
    private List<TutoriaDTO> tutorias;
}