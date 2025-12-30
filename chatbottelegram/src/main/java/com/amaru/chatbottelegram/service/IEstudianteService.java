package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.EstudianteDTO;

import java.util.List;

public interface IEstudianteService {
    List<EstudianteDTO> getEstudiantes();
    EstudianteDTO findByCedula(String cedula);
}