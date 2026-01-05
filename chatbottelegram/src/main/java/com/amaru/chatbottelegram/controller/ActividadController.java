package com.amaru.chatbottelegram.controller;

import com.amaru.chatbottelegram.dto.ActividadDTO;
import com.amaru.chatbottelegram.dto.CrearActividadDTO;
import com.amaru.chatbottelegram.service.ActividadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actividades")
public class ActividadController {

    @Autowired
    private ActividadService actividadService;

    @Operation(
            summary = "Obtener actividades por materia",
            description = "Devuelve un listado de actividades para una materia específica"
    )
    @ApiResponse(responseCode = "200", description = "Actividades encontradas")
    @GetMapping("/materia/{materiaId}")
    public ResponseEntity<List<ActividadDTO>> getActividadesPorMateria(@PathVariable Long materiaId) {
        return ResponseEntity.ok(actividadService.getActividadesPorMateria(materiaId));
    }

    @Operation(
            summary = "Obtener actividad por ID",
            description = "Devuelve una actividad específica por su ID"
    )
    @ApiResponse(responseCode = "200", description = "Actividad encontrada")
    @ApiResponse(responseCode = "404", description = "Actividad no encontrada")
    @GetMapping("/{id}")
    public ResponseEntity<ActividadDTO> getActividadPorId(@PathVariable Long id) {
        return ResponseEntity.ok(actividadService.getActividadPorId(id));
    }

    @Operation(
            summary = "Crear nueva actividad",
            description = "Crea una nueva actividad con sus recursos asociados"
    )
    @ApiResponse(responseCode = "201", description = "Actividad creada exitosamente")
    @ApiResponse(responseCode = "404", description = "Materia no encontrada")
    @PostMapping
    public ResponseEntity<ActividadDTO> crearActividad(@RequestBody CrearActividadDTO crearActividadDTO) {
        ActividadDTO actividadCreada = actividadService.crearActividad(crearActividadDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(actividadCreada);
    }

    @Operation(
            summary = "Eliminar actividad",
            description = "Elimina una actividad y sus recursos asociados"
    )
    @ApiResponse(responseCode = "204", description = "Actividad eliminada exitosamente")
    @ApiResponse(responseCode = "404", description = "Actividad no encontrada")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarActividad(@PathVariable Long id) {
        actividadService.eliminarActividad(id);
        return ResponseEntity.noContent().build();
    }
}

