package com.amaru.chatbottelegram.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TutoriaResponseDTO {
    private String mensaje;
    private Long tutoriaId;
}