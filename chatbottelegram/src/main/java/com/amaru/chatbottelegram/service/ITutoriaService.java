package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.CrearTutoriaDTO;
import com.amaru.chatbottelegram.dto.TutoriaDTO;
import com.amaru.chatbottelegram.model.Tutoria;

public interface ITutoriaService {
    TutoriaDTO crearTutoria(CrearTutoriaDTO crearTutoriaDTO);
}
