package com.amaru.chatbottelegram.controller;

import com.amaru.chatbottelegram.dto.MateriaDTO;
import com.amaru.chatbottelegram.service.MateriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {

    @Autowired
    private MateriaService materiaService;

    @Operation(
            summary = "Obtener listado de Materias",
            description = "Devuelve un listado de materias de estudiante por cédula"
    )
    @ApiResponse(responseCode = "200", description = "Materias encontradas")
    @ApiResponse(responseCode = "404", description = "Materias no encontradas")
    @GetMapping("/{cedula}")
    public ResponseEntity<List<MateriaDTO>> getMaterias(@PathVariable String cedula){
        return ResponseEntity.ok(materiaService.getMateriasPorCedula(cedula));
    }
}
