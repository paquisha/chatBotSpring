package com.amaru.chatbottelegram.controller;

import com.amaru.chatbottelegram.dto.EstudianteDTO;
import com.amaru.chatbottelegram.service.IEstudianteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private IEstudianteService estudianteService;

    @Operation(
            summary = "Obtener Estudiante",
            description = "Devuelve un estudiante por cédula"
    )
    @ApiResponse(responseCode = "200", description = "Estudiante encontrado")
    @ApiResponse(responseCode = "404", description = "Estudiante no encontrado")
    @GetMapping("/{cedula}")
    public ResponseEntity<EstudianteDTO> getEstudianteById(
            @Parameter(description = "Cédula del estudiante", required = true, example = "1234567890")
            @PathVariable String cedula) {
        return ResponseEntity.ok(estudianteService.findByCedula(cedula));
    }
}
