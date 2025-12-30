package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.HorarioCompletoDTO;
import com.amaru.chatbottelegram.dto.HorarioDisponibleDTO;
import com.amaru.chatbottelegram.model.Horario;
import com.amaru.chatbottelegram.model.Tutor;
import com.amaru.chatbottelegram.repository.TutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class HorarioService implements IHorarioService {

    @Autowired
    private TutorRepository tutorRepository;

    @Override
    public List<HorarioDisponibleDTO> getHorariosPorTutor(Long materiaId) {
        List<Tutor> tutores = tutorRepository.findByMateriaId(materiaId);

        return tutores.stream()
                .flatMap(tutor -> tutor.getHorarios().stream()
                        .filter(Horario::isDisponible)
                        .map(h -> new HorarioDisponibleDTO(
                                h.getId(), tutor.getId(), tutor.getNombre(),
                                h.getDiaSemana(), h.getHoraInicio(), h.getHoraFin()
                        )))
                .collect(Collectors.toList());
    }

    @Override
    public List<HorarioCompletoDTO> getHorariosCompletosPorMateria(Long materiaId) {
        List<Tutor> tutores = tutorRepository.findByMateriaId(materiaId);

        return tutores.stream()
                .flatMap(tutor -> tutor.getHorarios().stream()
                        .map(horario -> HorarioCompletoDTO.builder()
                                .horarioId(horario.getId())
                                .diaSemana(horario.getDiaSemana())
                                .horaInicio(horario.getHoraInicio())
                                .horaFin(horario.getHoraFin())
                                .tutorId(tutor.getId())
                                .tutorNombre(tutor.getNombre())
                                .materiaId(tutor.getMateria().getId())
                                .materiaNombre(tutor.getMateria().getNombre())
                                .build()))
                .collect(Collectors.toList());
    }
}