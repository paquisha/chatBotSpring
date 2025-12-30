package com.amaru.chatbottelegram.dto;

import com.amaru.chatbottelegram.model.Curso;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstudianteDTO {
    private long id;
    private String cedula;
    private String nombre;
    private Long cursoid;
    //private List<TutoriaDTO> tutorias;
}