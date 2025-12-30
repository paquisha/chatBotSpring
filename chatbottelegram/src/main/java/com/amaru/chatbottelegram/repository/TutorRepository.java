package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.dto.TutorDTO;
import com.amaru.chatbottelegram.model.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TutorRepository extends JpaRepository<Tutor, Long> {
    List<Tutor> findByMateriaId(Long materiaId);
}