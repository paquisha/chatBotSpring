package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.EstudianteDTO;
import com.amaru.chatbottelegram.exception.NotFoundException;
import com.amaru.chatbottelegram.mapper.Mapper;
import com.amaru.chatbottelegram.model.Estudiante;
import com.amaru.chatbottelegram.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService implements IEstudianteService {
    @Autowired
    private EstudianteRepository repo;

    public EstudianteDTO findByCedula(String cedula) {
        Estudiante estudiante = repo.findByCedula(cedula).orElse(null);
        if (estudiante == null) {
            throw new NotFoundException("Estudiante no encontrado");
        }
        return Mapper.toDTO(estudiante);
    }

    @Override
    public List<EstudianteDTO> getEstudiantes() {
        return List.of();
    }
}