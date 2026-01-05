package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.model.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByMateriaId(Long materiaId);
}

