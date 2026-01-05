package com.amaru.chatbottelegram.mapper;

import com.amaru.chatbottelegram.dto.*;
import com.amaru.chatbottelegram.model.*;

import java.util.List;

public class Mapper {
    public static EstudianteDTO toDTO(Estudiante estudiante) {
        if (estudiante == null) return null;

        return EstudianteDTO.builder()
                .id(estudiante.getId())
                .cedula(estudiante.getCedula())
                .nombre(estudiante.getNombre())
                .cursoid(estudiante.getCurso().getId()).build();
    }

    public static MateriaDTO toDTO(Materia materia) {
        if (materia == null) return null;

        return MateriaDTO.builder()
                .id(materia.getId())
                .nombre(materia.getNombre())
                .build();
    }

    public static TutorDTO toDTO(Tutor tutor) {
        if (tutor == null) return null;

        return TutorDTO.builder()
                .id(tutor.getId())
                .nombre(tutor.getNombre())
                .materia(toDTO(tutor.getMateria()))
                .build();
    }

    public static HorarioDTO toDTO(Horario horario) {
        if (horario == null) return null;

        return HorarioDTO.builder()
                .id(horario.getId())
                .diaSemana(horario.getDiaSemana())
                .horaInicio(horario.getHoraInicio())
                .horaFin(horario.getHoraFin())
                .disponible(horario.isDisponible())
                .tutor(toDTO(horario.getTutor()))
                .build();
    }

    public static TutoriaDTO toDTO(Tutoria tutoria) {
        if (tutoria == null) return null;

        return TutoriaDTO.builder()
                .id(tutoria.getId())
                .estudiante(toDTO(tutoria.getEstudiante()))
                .tutor(toDTO(tutoria.getTutor()))
                .materia(toDTO(tutoria.getMateria()))
                .horario(toDTO(tutoria.getHorario()))
                .fechaCreacion(tutoria.getFechaCreacion())
                .build();
    }

    public static RecursoDTO toDTO(Recurso recurso) {
        if (recurso == null) return null;

        return RecursoDTO.builder()
                .id(recurso.getId())
                .urlGoogleDrive(recurso.getUrlGoogleDrive())
                .nombre(recurso.getNombre())
                .build();
    }

    public static ActividadDTO toDTO(Actividad actividad) {
        if (actividad == null) return null;

        List<RecursoDTO> recursosDTO = null;
        if (actividad.getRecursos() != null) {
            recursosDTO = actividad.getRecursos().stream()
                    .map(Mapper::toDTO)
                    .toList();
        }

        return ActividadDTO.builder()
                .id(actividad.getId())
                .nombre(actividad.getNombre())
                .descripcion(actividad.getDescripcion())
                .materia(toDTO(actividad.getMateria()))
                .recursos(recursosDTO)
                .build();
    }
}
