package com.amaru.chatbottelegram.bot;

import lombok.Data;

@Data
public class TutoriaState {
    private String cedula;
    private Long materiaId;
    private String materiaNombre;
    private Long horarioId;
    
    public boolean isComplete() {
        return cedula != null && materiaId != null && horarioId != null;
    }
}