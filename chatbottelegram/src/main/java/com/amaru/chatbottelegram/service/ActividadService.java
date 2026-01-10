package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.ActividadDTO;
import com.amaru.chatbottelegram.dto.CrearActividadDTO;
import com.amaru.chatbottelegram.exception.NotFoundException;
import com.amaru.chatbottelegram.mapper.Mapper;
import com.amaru.chatbottelegram.model.Actividad;
import com.amaru.chatbottelegram.model.Materia;
import com.amaru.chatbottelegram.model.Recurso;
import com.amaru.chatbottelegram.repository.ActividadRepository;
import com.amaru.chatbottelegram.repository.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ActividadService implements IActividadService {

    @Autowired
    private ActividadRepository actividadRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    @Override
    public List<ActividadDTO> getActividadesPorMateria(Long materiaId) {
        List<Actividad> actividades = actividadRepository.findByMateriaId(materiaId);
        return actividades.stream()
                .map(Mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ActividadDTO> getActividadesPorNombreMateria(String nombreMateria) {
        // Primero buscar la materia por nombre (exacta o parcial)
        Materia materia = materiaRepository.findByNombreIgnoreCase(nombreMateria)
                .orElse(null);
        
        if (materia == null) {
            // Si no encuentra exacta, buscar coincidencia parcial
            List<Materia> materias = materiaRepository.findByNombreContainingIgnoreCase(nombreMateria);
            if (materias.isEmpty()) {
                throw new NotFoundException("Materia no encontrada: " + nombreMateria);
            }
            materia = materias.get(0);
        }
        
        List<Actividad> actividades = actividadRepository.findByMateriaId(materia.getId());
        return actividades.stream()
                .map(Mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ActividadDTO getActividadPorId(Long id) {
        Actividad actividad = actividadRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Actividad no encontrada"));
        return Mapper.toDTO(actividad);
    }

    @Override
    @Transactional
    public ActividadDTO crearActividad(CrearActividadDTO crearActividadDTO) {
        Materia materia = materiaRepository.findById(crearActividadDTO.getMateriaId())
                .orElseThrow(() -> new NotFoundException("Materia no encontrada"));

        Actividad actividad = Actividad.builder()
                .nombre(crearActividadDTO.getNombre())
                .descripcion(crearActividadDTO.getDescripcion())
                .materia(materia)
                .build();

        // Crear recursos si existen
        if (crearActividadDTO.getRecursos() != null && !crearActividadDTO.getRecursos().isEmpty()) {
            List<Recurso> recursos = crearActividadDTO.getRecursos().stream()
                    .map(recursoDTO -> Recurso.builder()
                            .urlGoogleDrive(recursoDTO.getUrlGoogleDrive())
                            .nombre(recursoDTO.getNombre())
                            .actividad(actividad)
                            .build())
                    .collect(Collectors.toList());
            actividad.setRecursos(recursos);
        }

        Actividad actividadGuardada = actividadRepository.save(actividad);
        return Mapper.toDTO(actividadGuardada);
    }

    @Override
    @Transactional
    public void eliminarActividad(Long id) {
        if (!actividadRepository.existsById(id)) {
            throw new NotFoundException("Actividad no encontrada");
        }
        actividadRepository.deleteById(id);
    }
}

