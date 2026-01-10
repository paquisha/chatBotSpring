package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {
    
    // Buscar materia por nombre exacto (ignorando mayúsculas/minúsculas)
    Optional<Materia> findByNombreIgnoreCase(String nombre);
    
    // Buscar materias que contengan el texto (búsqueda parcial)
    @Query("SELECT m FROM Materia m WHERE LOWER(m.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<Materia> findByNombreContainingIgnoreCase(@Param("nombre") String nombre);
}