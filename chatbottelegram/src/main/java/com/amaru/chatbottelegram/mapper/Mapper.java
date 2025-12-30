package com.amaru.chatbottelegram.mapper;

import com.amaru.chatbottelegram.dto.*;
import com.amaru.chatbottelegram.model.*;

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
}
