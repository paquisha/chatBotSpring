package com.amaru.chatbottelegram.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoMateriaDTO {
    private Long id;
    private CursoDTO curso;
    private MateriaDTO materia;
}