package com.amaru.chatbottelegram.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HorarioCompletoDTO {
    private String diaSemana;
    private String horaInicio;
    private String horaFin;
    private String tutorNombre;
    private String materiaNombre;
    private Long horarioId;
    private Long tutorId;
    private Long materiaId;
}