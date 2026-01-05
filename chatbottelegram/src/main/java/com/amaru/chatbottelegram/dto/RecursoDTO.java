package com.amaru.chatbottelegram.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecursoDTO {
    private Long id;
    private String urlGoogleDrive;
    private String nombre;
}

