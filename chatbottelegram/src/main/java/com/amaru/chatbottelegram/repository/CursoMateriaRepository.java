package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.dto.CursoMateriaDTO;
import com.amaru.chatbottelegram.model.CursoMateria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoMateriaRepository extends JpaRepository<CursoMateria, Long> {
    List<CursoMateria> findByCursoId(Long cursoId);
}