package com.amaru.chatbottelegram.service;

import com.amaru.chatbottelegram.dto.CrearTutoriaDTO;
import com.amaru.chatbottelegram.dto.TutoriaDTO;
import com.amaru.chatbottelegram.exception.NotFoundException;
import com.amaru.chatbottelegram.mapper.Mapper;
import com.amaru.chatbottelegram.model.Estudiante;
import com.amaru.chatbottelegram.model.Horario;
import com.amaru.chatbottelegram.model.Materia;
import com.amaru.chatbottelegram.model.Tutor;
import com.amaru.chatbottelegram.model.Tutoria;
import com.amaru.chatbottelegram.repository.EstudianteRepository;
import com.amaru.chatbottelegram.repository.HorarioRepository;
import com.amaru.chatbottelegram.repository.MateriaRepository;
import com.amaru.chatbottelegram.repository.TutorRepository;
import com.amaru.chatbottelegram.repository.TutoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TutoriaService implements ITutoriaService {

    @Autowired
    private EstudianteRepository estudianteRepository;
    @Autowired
    private HorarioRepository horarioRepository;
    @Autowired
    private TutorRepository tutorRepository;
    @Autowired
    private TutoriaRepository tutoriaRepository;
    @Autowired
    private MateriaRepository materiaRepository;

    @Transactional
    public TutoriaDTO crearTutoria(CrearTutoriaDTO crearDto) {
        Estudiante estudiante = estudianteRepository.findByCedula(crearDto.getCedula()).orElseThrow(() -> new NotFoundException("Estudiante no encontrado"));

        Horario horario = horarioRepository.findById(crearDto.getHorarioId()).orElseThrow(() -> new NotFoundException("Horario no encontrado"));

        if (!horario.isDisponible()) {
            throw new IllegalStateException("Horario no disponible");
        }

        Materia materia = materiaRepository.findById(crearDto.getMateriaId()).orElseThrow(() -> new NotFoundException("Materia no encontrada"));

        Tutor tutor = horario.getTutor();
        if (tutor.getMateria() != null && tutor.getMateria().getId() != crearDto.getMateriaId()) {
            throw new IllegalArgumentException("El tutor no imparte la materia solicitada");
        }

        Tutoria tutoria = new Tutoria();
        tutoria.setEstudiante(estudiante);
        tutoria.setTutor(tutor);
        tutoria.setMateria(materia);
        tutoria.setHorario(horario);

        horario.setDisponible(false);
        horarioRepository.save(horario);

        Tutoria tutoriaGuardada = tutoriaRepository.save(tutoria);
        return Mapper.toDTO(tutoriaGuardada);
    }
}