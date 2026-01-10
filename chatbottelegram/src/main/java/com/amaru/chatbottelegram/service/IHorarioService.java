package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.HorarioCompletoDTO;
import com.amaru.chatbottelegram.dto.HorarioDisponibleDTO;

import java.util.List;

public interface IHorarioService {
    List<HorarioDisponibleDTO> getHorariosPorTutor(Long materiaId);
    List<HorarioDisponibleDTO> getHorariosPorNombreMateria(String nombreMateria);
    
    List<HorarioCompletoDTO> getHorariosCompletosPorMateria(Long materiaId);
    List<HorarioCompletoDTO> getHorariosCompletosPorNombreMateria(String nombreMateria);
}
