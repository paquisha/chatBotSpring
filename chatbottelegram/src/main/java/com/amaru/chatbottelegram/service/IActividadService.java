package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.ActividadDTO;
import com.amaru.chatbottelegram.dto.CrearActividadDTO;

import java.util.List;

public interface IActividadService {
    List<ActividadDTO> getActividadesPorMateria(Long materiaId);
    List<ActividadDTO> getActividadesPorNombreMateria(String nombreMateria);
    ActividadDTO getActividadPorId(Long id);
    ActividadDTO crearActividad(CrearActividadDTO crearActividadDTO);
    void eliminarActividad(Long id);
}

