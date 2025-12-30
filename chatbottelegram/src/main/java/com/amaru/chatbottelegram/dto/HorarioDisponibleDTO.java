package com.amaru.chatbottelegram.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HorarioDisponibleDTO {
    private Long horarioId;
    private Long tutorId;
    private String tutorNombre;
    private String dia;
    private String horaInicio;
    private String horaFin;
}