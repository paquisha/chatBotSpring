package com.amaru.chatbottelegram.controller;

import com.amaru.chatbottelegram.dto.CrearTutoriaDTO;
import com.amaru.chatbottelegram.dto.TutoriaDTO;
import com.amaru.chatbottelegram.service.TutoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/tutorias")
public class TutoriaController {

    @Autowired
    private TutoriaService tutoriaService;


    @Operation(
            summary = "Crea una tutoria",
            description = "Devuelve una tutoria de estudiante por cédula"
    )
    @ApiResponse(responseCode = "200", description = "Tutoria creada")
    @ApiResponse(responseCode = "404", description = "No se creo la tutoria")
    @PostMapping
    public ResponseEntity<TutoriaDTO> crearTutoria(@RequestBody CrearTutoriaDTO tutoriaDTO) {
        TutoriaDTO tutoria = tutoriaService.crearTutoria(tutoriaDTO);
        return ResponseEntity.created(URI.create("/api/tutorias" + tutoria.getId())).body(tutoria);
    }
}