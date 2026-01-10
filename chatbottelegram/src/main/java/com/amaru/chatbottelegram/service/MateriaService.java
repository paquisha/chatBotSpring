package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.MateriaDTO;
import com.amaru.chatbottelegram.exception.NotFoundException;
import com.amaru.chatbottelegram.mapper.Mapper;
import com.amaru.chatbottelegram.model.CursoMateria;
import com.amaru.chatbottelegram.model.Estudiante;
import com.amaru.chatbottelegram.model.Materia;
import com.amaru.chatbottelegram.repository.CursoRepository;
import com.amaru.chatbottelegram.repository.EstudianteRepository;
import com.amaru.chatbottelegram.repository.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class MateriaService implements IMateriaService {
    @Autowired
    private EstudianteRepository estRepo;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    public List<MateriaDTO> getMateriasPorCedula(String cedula) {
        Estudiante estudiante = estRepo.findByCedula(cedula)
                .orElseThrow(() -> new NotFoundException("Estudiante no encontrado"));

        if (estudiante.getCurso() == null) {
            throw new IllegalStateException("El estudiante no está asociado a ningún curso");
        }

        return estudiante.getCurso().getCursoMateria().stream()
                .map(CursoMateria::getMateria)
                .map(Mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MateriaDTO buscarMateriaPorNombre(String nombre) {
        // Primero intentar búsqueda exacta
        Materia materia = materiaRepository.findByNombreIgnoreCase(nombre)
                .orElse(null);
        
        if (materia == null) {
            // Si no encuentra exacta, buscar coincidencia parcial
            List<Materia> materias = materiaRepository.findByNombreContainingIgnoreCase(nombre);
            if (materias.isEmpty()) {
                throw new NotFoundException("Materia no encontrada: " + nombre);
            }
            // Si hay varias coincidencias, tomar la primera
            materia = materias.get(0);
        }
        
        return Mapper.toDTO(materia);
    }

    @Override
    public List<MateriaDTO> buscarMateriasPorNombre(String nombre) {
        List<Materia> materias = materiaRepository.findByNombreContainingIgnoreCase(nombre);
        return materias.stream()
                .map(Mapper::toDTO)
                .collect(Collectors.toList());
    }
}