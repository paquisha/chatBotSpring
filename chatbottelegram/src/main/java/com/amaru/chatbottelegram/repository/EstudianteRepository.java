package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.dto.EstudianteDTO;
import com.amaru.chatbottelegram.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByCedula(String cedula);
}