package com.amaru.chatbottelegram.controller;

import com.amaru.chatbottelegram.dto.HorarioCompletoDTO;
import com.amaru.chatbottelegram.dto.HorarioDisponibleDTO;
import com.amaru.chatbottelegram.service.IHorarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/horarios")
public class HorarioController {

    @Autowired
    private IHorarioService horarioService;

    @Operation(
            summary = "Obtener horarios disponibles por tutor",
            description = "Devuelve horarios disponibles filtrados por materia ID"
    )
    @ApiResponse(responseCode = "200", description = "Horarios encontrados")
    @ApiResponse(responseCode = "404", description = "No se encontraron horarios")
    @GetMapping("/tutor/{materiaId}")
    public ResponseEntity<List<HorarioDisponibleDTO>> getHorariosPorMateria(
            @Parameter(description = "ID de la materia", required = true, example = "1")
            @PathVariable Long materiaId) {
        return ResponseEntity.ok(horarioService.getHorariosPorTutor(materiaId));
    }

    @Operation(
            summary = "Obtener horarios completos por materia",
            description = "Devuelve información completa de horarios (día, hora, tutor, materia) filtrados por materia ID"
    )
    @ApiResponse(responseCode = "200", description = "Horarios encontrados")
    @ApiResponse(responseCode = "404", description = "No se encontraron horarios")
    @GetMapping("/materia/{materiaId}")
    public ResponseEntity<List<HorarioCompletoDTO>> getHorariosCompletosPorMateria(
            @Parameter(description = "ID de la materia", required = true, example = "3")
            @PathVariable Long materiaId) {
        return ResponseEntity.ok(horarioService.getHorariosCompletosPorMateria(materiaId));
    }
}