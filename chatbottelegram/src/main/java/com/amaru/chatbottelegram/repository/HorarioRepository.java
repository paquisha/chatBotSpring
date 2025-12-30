package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.model.Horario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HorarioRepository extends JpaRepository<Horario, Long> {
    List<Horario> findByTutorIdAndDisponibleTrue(Long tutorId);
}