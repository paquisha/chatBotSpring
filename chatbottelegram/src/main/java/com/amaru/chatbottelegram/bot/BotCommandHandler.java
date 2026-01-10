package com.amaru.chatbottelegram.bot;

import com.amaru.chatbottelegram.dto.*;
import com.amaru.chatbottelegram.exception.NotFoundException;
import com.amaru.chatbottelegram.service.IActividadService;
import com.amaru.chatbottelegram.service.IEstudianteService;
import com.amaru.chatbottelegram.service.IHorarioService;
import com.amaru.chatbottelegram.service.IMateriaService;
import com.amaru.chatbottelegram.service.ITutoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

@Component
public class BotCommandHandler {

    @Autowired
    private IEstudianteService estudianteService;

    @Autowired
    private IMateriaService materiaService;

    @Autowired
    private ITutoriaService tutoriaService;

    @Autowired
    private IHorarioService horarioService;

    @Autowired
    private IActividadService actividadService;

    public BotResponse handleCommand(String messageText, Long chatId, String userName) {
        String command = messageText.split(" ")[0].toLowerCase();

        // Verificar si hay un estado de tutoría activo y el mensaje no es un comando
        if (ConversationState.hasTutoriaState(chatId) && !messageText.startsWith("/")) {
            return handleTutoriaFlow(messageText, chatId);
        }

        switch (command) {
            case "/start":
                return new BotResponse(getWelcomeMessage(userName));
            
            case "/help":
            case "/ayuda":
                return new BotResponse(getHelpMessage());
            
            case "/estudiante":
                return new BotResponse(handleEstudianteCommand(messageText));
            
            case "/materias":
                return new BotResponse(handleMateriasCommand(messageText));

            case "/horario":
                return new BotResponse(handleHorariosPorTutorCommand(messageText));
            
            case "/horariosmateria":
            case "/horarios":
                return new BotResponse(handleHorariosPorMateriaCommand(messageText));
            
            case "/creartutoria":
                return handleCrearTutoriaCommand(chatId);
            
            case "/actividades":
                return new BotResponse(handleActividadesCommand(messageText));
            
            case "/actividad":
                return new BotResponse(handleActividadCommand(messageText));
            
            case "/menuactividades":
                return new BotResponse(handleMenuActividadesCommand(messageText));
            
            case "/cancelar":
            case "/cancel":
                ConversationState.clearTutoriaState(chatId);
                return new BotResponse("❌ Proceso de creación de tutoría cancelado.");
            
            default:
                return new BotResponse("❓ Comando no reconocido. Usa /help para ver los comandos disponibles.");
        }
    }

    public BotResponse handleCallback(String callbackData, Long chatId, String userName) {
        if (callbackData.startsWith("materia_")) {
            // Selección de materia
            Long materiaId = Long.parseLong(callbackData.substring(8));
            return handleMateriaSelected(materiaId, chatId);
        } else if (callbackData.startsWith("horario_")) {
            // Selección de horario
            Long horarioId = Long.parseLong(callbackData.substring(8));
            return handleHorarioSelected(horarioId, chatId);
        } else if (callbackData.equals("confirmar_tutoria")) {
            // Confirmar creación de tutoría
            return handleConfirmarTutoria(chatId);
        } else if (callbackData.equals("cancelar_tutoria")) {
            // Cancelar creación de tutoría
            ConversationState.clearTutoriaState(chatId);
            return new BotResponse("❌ Proceso de creación de tutoría cancelado.");
        }
        
        return null;
    }

    private String getWelcomeMessage(String userName) {
        return "👋 ¡Hola " + userName + "! Bienvenido al Bot de Tutorías.\n\n" +
               "📚 Este bot te ayuda a gestionar tus tutorías.\n\n" +
               "Usa /help para ver los comandos disponibles.";
    }

    private String getHelpMessage() {
        return "📖 <b>Comandos disponibles:</b>\n\n" +
               "/start - Iniciar el bot\n" +
               "/help - Mostrar esta ayuda\n" +
               "/estudiante [cédula] - Obtener información de un estudiante\n" +
               "/materias [cédula] - Listar materias de un estudiante\n" +
               //"/horario [nombre materia] - Listar horarios disponibles por materia\n" +
               //"/horariosmateria [nombre materia] - Listar horarios completos por materia\n" +
               "/creartutoria - Crear una tutoría (flujo interactivo con botones)\n" +
               "/actividades [nombre materia] - Listar actividades de una materia\n" +
               "/actividad [actividadId] - Ver actividad específica con recursos\n" +
               "/menuactividades [nombre materia] - Menú completo de actividades y recursos\n" +
               "/cancelar - Cancelar proceso de creación de tutoría\n\n" +
               "💡 <b>Flujo de creación de tutoría:</b>\n" +
               "1. Escribe /creartutoria\n" +
               "2. Ingresa tu cédula\n" +
               "3. Selecciona una materia (botones)\n" +
               "4. Selecciona un horario (botones)\n" +
               "5. Confirma la creación\n\n" +
               "💡 <i>Ejemplo: /estudiante 1234567890</i>\n" +
               "💡 <i>Ejemplo: /horariosmateria Programación</i>\n" +
               "💡 <i>Ejemplo: /actividades Matemáticas</i>";
    }

    private String handleEstudianteCommand(String messageText) {
        try {
            String[] parts = messageText.split(" ");
            if (parts.length < 2) {
                return "❌ Por favor, proporciona la cédula del estudiante.\n" +
                       "💡 Ejemplo: /estudiante 1234567890";
            }

            String cedula = parts[1];
            EstudianteDTO estudiante = estudianteService.findByCedula(cedula);

            return "👤 <b>Información del Estudiante</b>\n\n" +
                   "🆔 <b>ID:</b> " + estudiante.getId() + "\n" +
                   "🆔 <b>Cédula:</b> " + estudiante.getCedula() + "\n" +
                   "👤 <b>Nombre:</b> " + estudiante.getNombre() + "\n" +
                   (estudiante.getCursoid() != null ? 
                    "📚 <b>Curso ID:</b> " + estudiante.getCursoid() + "\n" : 
                    "📚 <b>Curso:</b> No asignado\n");

        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar el estudiante: " + e.getMessage();
        }
    }

    private String handleMateriasCommand(String messageText) {
        try {
            String[] parts = messageText.split(" ");
            if (parts.length < 2) {
                return "❌ Por favor, proporciona la cédula del estudiante.\n" +
                       "💡 Ejemplo: /materias 1234567890";
            }

            String cedula = parts[1];
            List<MateriaDTO> materias = materiaService.getMateriasPorCedula(cedula);

            if (materias.isEmpty()) {
                return "📚 No se encontraron materias para este estudiante.";
            }

            StringBuilder response = new StringBuilder("📚 <b>Materias del Estudiante:</b>\n\n");
            for (MateriaDTO materia : materias) {
                response.append("• ").append(materia.getNombre())
                       .append(" (ID: ").append(materia.getId()).append(")\n");
            }

            return response.toString();

        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar las materias: " + e.getMessage();
        }
    }

    private BotResponse handleCrearTutoriaCommand(Long chatId) {
        // Iniciar el flujo interactivo
        TutoriaState state = new TutoriaState();
        ConversationState.setTutoriaState(chatId, state);
        
        return new BotResponse("📝 <b>Crear Nueva Tutoría</b>\n\n" +
                              "👤 Por favor, ingresa tu <b>cédula</b>:\n\n" +
                              "💡 Ejemplo: 1234567890\n\n" +
                              "❌ Escribe /cancelar para cancelar el proceso.");
    }

    private BotResponse handleTutoriaFlow(String messageText, Long chatId) {
        TutoriaState state = ConversationState.getTutoriaState(chatId);
        
        if (state.getCedula() == null) {
            // Paso 1: Guardar cédula y mostrar materias
            String cedula = messageText.trim();
            try {
                // Validar que el estudiante existe
                EstudianteDTO estudiante = estudianteService.findByCedula(cedula);
                state.setCedula(cedula);
                
                // Obtener materias del estudiante
                List<MateriaDTO> materias = materiaService.getMateriasPorCedula(cedula);
                
                if (materias.isEmpty()) {
                    ConversationState.clearTutoriaState(chatId);
                    return new BotResponse("❌ No se encontraron materias para este estudiante.");
                }
                
                // Crear botones para las materias
                InlineKeyboardMarkup keyboard = createMateriasKeyboard(materias);
                
                StringBuilder response = new StringBuilder("👤 <b>Estudiante:</b> " + estudiante.getNombre() + "\n\n");
                response.append("📚 <b>Selecciona una materia:</b>\n\n");
                
                return new BotResponse(response.toString(), keyboard);
                
            } catch (NotFoundException e) {
                ConversationState.clearTutoriaState(chatId);
                return new BotResponse("❌ Estudiante no encontrado. Por favor, verifica tu cédula.");
            } catch (Exception e) {
                ConversationState.clearTutoriaState(chatId);
                return new BotResponse("❌ Error al buscar el estudiante: " + e.getMessage());
            }
        }
        
        return new BotResponse("⚠️ Por favor, selecciona una opción usando los botones.");
    }

    private BotResponse handleMateriaSelected(Long materiaId, Long chatId) {
        TutoriaState state = ConversationState.getTutoriaState(chatId);
        
        try {
            // Buscar la materia por ID en las materias del estudiante
            List<MateriaDTO> todasMaterias = materiaService.getMateriasPorCedula(state.getCedula());
            MateriaDTO materiaSeleccionada = todasMaterias.stream()
                    .filter(m -> m.getId().equals(materiaId))
                    .findFirst()
                    .orElseThrow(() -> new NotFoundException("Materia no encontrada"));
            
            state.setMateriaId(materiaId);
            state.setMateriaNombre(materiaSeleccionada.getNombre());
            
            // Obtener horarios disponibles para esta materia
            List<HorarioDisponibleDTO> horarios = horarioService.getHorariosPorTutor(materiaId);
            
            if (horarios.isEmpty()) {
                ConversationState.clearTutoriaState(chatId);
                return new BotResponse("❌ No hay horarios disponibles para la materia: " + materiaSeleccionada.getNombre());
            }
            
            // Crear botones para los horarios
            InlineKeyboardMarkup keyboard = createHorariosKeyboard(horarios);
            
            StringBuilder response = new StringBuilder("📚 <b>Materia seleccionada:</b> " + materiaSeleccionada.getNombre() + "\n\n");
            response.append("📅 <b>Selecciona un horario disponible:</b>\n\n");
            
            return new BotResponse(response.toString(), keyboard);
            
        } catch (Exception e) {
            ConversationState.clearTutoriaState(chatId);
            return new BotResponse("❌ Error al obtener los horarios: " + e.getMessage());
        }
    }

    private BotResponse handleHorarioSelected(Long horarioId, Long chatId) {
        TutoriaState state = ConversationState.getTutoriaState(chatId);
        
        try {
            // Obtener información del horario
            List<HorarioDisponibleDTO> horarios = horarioService.getHorariosPorTutor(state.getMateriaId());
            HorarioDisponibleDTO horarioSeleccionado = horarios.stream()
                    .filter(h -> h.getHorarioId().equals(horarioId))
                    .findFirst()
                    .orElseThrow(() -> new NotFoundException("Horario no encontrado"));
            
            state.setHorarioId(horarioId);
            
            // Crear botones de confirmación
            InlineKeyboardMarkup keyboard = createConfirmacionKeyboard();
            
            StringBuilder response = new StringBuilder("✅ <b>Resumen de la Tutoría</b>\n\n");
            response.append("👤 <b>Estudiante:</b> ").append(state.getCedula()).append("\n");
            response.append("📚 <b>Materia:</b> ").append(state.getMateriaNombre()).append("\n");
            response.append("👨‍🏫 <b>Tutor:</b> ").append(horarioSeleccionado.getTutorNombre()).append("\n");
            response.append("📆 <b>Día:</b> ").append(horarioSeleccionado.getDia()).append("\n");
            response.append("🕐 <b>Hora:</b> ").append(horarioSeleccionado.getHoraInicio())
                    .append(" - ").append(horarioSeleccionado.getHoraFin()).append("\n\n");
            response.append("¿Confirmas la creación de esta tutoría?");
            
            return new BotResponse(response.toString(), keyboard);
            
        } catch (Exception e) {
            ConversationState.clearTutoriaState(chatId);
            return new BotResponse("❌ Error al obtener el horario: " + e.getMessage());
        }
    }

    private BotResponse handleConfirmarTutoria(Long chatId) {
        TutoriaState state = ConversationState.getTutoriaState(chatId);
        
        if (!state.isComplete()) {
            ConversationState.clearTutoriaState(chatId);
            return new BotResponse("❌ Error: Información incompleta. Por favor, inicia el proceso nuevamente.");
        }
        
        try {
            CrearTutoriaDTO crearTutoriaDTO = CrearTutoriaDTO.builder()
                    .cedula(state.getCedula())
                    .materiaId(state.getMateriaId())
                    .horarioId(state.getHorarioId())
                    .build();

            TutoriaDTO tutoria = tutoriaService.crearTutoria(crearTutoriaDTO);
            
            ConversationState.clearTutoriaState(chatId);
            
            return new BotResponse("✅ <b>¡Tutoría creada exitosamente!</b>\n\n" +
                                  "🆔 <b>ID Tutoría:</b> " + tutoria.getId() + "\n" +
                                  "👤 <b>Estudiante:</b> " + tutoria.getEstudiante().getNombre() + "\n" +
                                  "👨‍🏫 <b>Tutor:</b> " + tutoria.getTutor().getNombre() + "\n" +
                                  "📚 <b>Materia:</b> " + tutoria.getMateria().getNombre() + "\n" +
                                  "📅 <b>Fecha Creación:</b> " + tutoria.getFechaCreacion() + "\n");
            
        } catch (Exception e) {
            ConversationState.clearTutoriaState(chatId);
            return new BotResponse("❌ Error al crear la tutoría: " + e.getMessage());
        }
    }

    private InlineKeyboardMarkup createMateriasKeyboard(List<MateriaDTO> materias) {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        
        for (MateriaDTO materia : materias) {
            List<InlineKeyboardButton> row = new ArrayList<>();
            InlineKeyboardButton button = new InlineKeyboardButton();
            button.setText("📚 " + materia.getNombre());
            button.setCallbackData("materia_" + materia.getId());
            row.add(button);
            rows.add(row);
        }
        
        keyboard.setKeyboard(rows);
        return keyboard;
    }

    private InlineKeyboardMarkup createHorariosKeyboard(List<HorarioDisponibleDTO> horarios) {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        
        for (HorarioDisponibleDTO horario : horarios) {
            List<InlineKeyboardButton> row = new ArrayList<>();
            InlineKeyboardButton button = new InlineKeyboardButton();
            button.setText("📅 " + horario.getDia() + " " + horario.getHoraInicio() + "-" + horario.getHoraFin() + 
                          " (" + horario.getTutorNombre() + ")");
            button.setCallbackData("horario_" + horario.getHorarioId());
            row.add(button);
            rows.add(row);
        }
        
        // Botón cancelar
        List<InlineKeyboardButton> cancelRow = new ArrayList<>();
        InlineKeyboardButton cancelButton = new InlineKeyboardButton();
        cancelButton.setText("❌ Cancelar");
        cancelButton.setCallbackData("cancelar_tutoria");
        cancelRow.add(cancelButton);
        rows.add(cancelRow);
        
        keyboard.setKeyboard(rows);
        return keyboard;
    }

    private InlineKeyboardMarkup createConfirmacionKeyboard() {
        InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        
        List<InlineKeyboardButton> row = new ArrayList<>();
        
        InlineKeyboardButton confirmButton = new InlineKeyboardButton();
        confirmButton.setText("✅ Confirmar");
        confirmButton.setCallbackData("confirmar_tutoria");
        row.add(confirmButton);
        
        InlineKeyboardButton cancelButton = new InlineKeyboardButton();
        cancelButton.setText("❌ Cancelar");
        cancelButton.setCallbackData("cancelar_tutoria");
        row.add(cancelButton);
        
        rows.add(row);
        keyboard.setKeyboard(rows);
        return keyboard;
    }

    private String handleHorariosPorTutorCommand(String messageText) {
        try {
            String nombreMateria = extractParameter(messageText);
            if (nombreMateria.isEmpty()) {
                return "❌ Por favor, proporciona el nombre de la materia.\n" +
                        "💡 Ejemplo: /horario Matemáticas\n" +
                        "💡 Ejemplo: /horario Programación I";
            }

            List<HorarioDisponibleDTO> horarios = horarioService.getHorariosPorNombreMateria(nombreMateria);

            if (horarios.isEmpty()) {
                return "📅 No se encontraron horarios disponibles para esta materia.";
            }

            StringBuilder response = new StringBuilder("📅 <b>Horarios Disponibles:</b>\n\n");
            for (HorarioDisponibleDTO horario : horarios) {
                response.append("🆔 <b>ID:</b> ").append(horario.getHorarioId()).append("\n")
                        .append("👨‍🏫 <b>Tutor:</b> ").append(horario.getTutorNombre()).append("\n")
                        .append("📆 <b>Día:</b> ").append(horario.getDia()).append("\n")
                        .append("🕐 <b>Hora:</b> ").append(horario.getHoraInicio())
                        .append(" - ").append(horario.getHoraFin()).append("\n\n");
            }

            return response.toString();

        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar los horarios: " + e.getMessage();
        }
    }

    private String handleHorariosPorMateriaCommand(String messageText) {
        try {
            String nombreMateria = extractParameter(messageText);
            if (nombreMateria.isEmpty()) {
                return "❌ Por favor, proporciona el nombre de la materia.\n" +
                       "💡 Ejemplo: /horariosmateria Programación\n" +
                       "💡 Ejemplo: /horariosmateria Base de Datos";
            }

            List<HorarioCompletoDTO> horarios = horarioService.getHorariosCompletosPorNombreMateria(nombreMateria);

            if (horarios.isEmpty()) {
                return "📅 No se encontraron horarios para esta materia.";
            }

            StringBuilder response = new StringBuilder("📅 <b>Horarios Completos por Materia:</b>\n\n");
            
            // Agrupar por materia (aunque todos serán de la misma materia)
            String materiaNombre = horarios.get(0).getMateriaNombre();
            response.append("📚 <b>Materia:</b> ").append(materiaNombre).append("\n\n");

            for (HorarioCompletoDTO horario : horarios) {
                response.append("━━━━━━━━━━━━━━━━━━━━\n")
                       .append("🆔 <b>ID Horario:</b> ").append(horario.getHorarioId()).append("\n")
                       .append("👨‍🏫 <b>Tutor:</b> ").append(horario.getTutorNombre()).append("\n")
                       .append("📆 <b>Día:</b> ").append(horario.getDiaSemana()).append("\n")
                       .append("🕐 <b>Hora:</b> ").append(horario.getHoraInicio())
                       .append(" - ").append(horario.getHoraFin()).append("\n\n");
            }

            return response.toString();

        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar los horarios: " + e.getMessage();
        }
    }

    private String handleActividadesCommand(String messageText) {
        try {
            // Obtener todo el texto después del comando como nombre de materia
            String nombreMateria = extractParameter(messageText);
            if (nombreMateria.isEmpty()) {
                return "❌ Por favor, proporciona el nombre de la materia.\n" +
                       "💡 Ejemplo: /actividades Matemáticas\n" +
                       "💡 Ejemplo: /actividades Programación I";
            }

            List<ActividadDTO> actividades = actividadService.getActividadesPorNombreMateria(nombreMateria);

            if (actividades.isEmpty()) {
                return "📝 No se encontraron actividades para esta materia.";
            }

            StringBuilder response = new StringBuilder("📝 <b>Actividades de la Materia:</b>\n\n");
            
            if (!actividades.isEmpty() && actividades.get(0).getMateria() != null) {
                response.append("📚 <b>Materia:</b> ").append(actividades.get(0).getMateria().getNombre()).append("\n\n");
            }

            for (ActividadDTO actividad : actividades) {
                response.append("━━━━━━━━━━━━━━━━━━━━\n")
                       .append("🆔 <b>ID:</b> ").append(actividad.getId()).append("\n")
                       .append("📝 <b>Nombre:</b> ").append(actividad.getNombre()).append("\n");
                
                if (actividad.getDescripcion() != null && !actividad.getDescripcion().isEmpty()) {
                    response.append("📄 <b>Descripción:</b> ").append(actividad.getDescripcion()).append("\n");
                }
                
                int numRecursos = (actividad.getRecursos() != null) ? actividad.getRecursos().size() : 0;
                response.append("📎 <b>Recursos:</b> ").append(numRecursos).append("\n\n");
            }

            response.append("💡 Usa /actividad [id] para ver los recursos de una actividad específica.\n");
            response.append("💡 Ejemplo: /actividad ").append(actividades.get(0).getId());

            return response.toString();

        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar las actividades: " + e.getMessage();
        }
    }

    private String handleActividadCommand(String messageText) {
        try {
            String[] parts = messageText.split(" ");
            if (parts.length < 2) {
                return "❌ Por favor, proporciona el ID de la actividad.\n" +
                       "💡 Ejemplo: /actividad 1";
            }

            Long actividadId = Long.parseLong(parts[1]);
            ActividadDTO actividad = actividadService.getActividadPorId(actividadId);

            StringBuilder response = new StringBuilder("📝 <b>Detalles de la Actividad</b>\n\n");
            
            response.append("🆔 <b>ID:</b> ").append(actividad.getId()).append("\n")
                   .append("📝 <b>Nombre:</b> ").append(actividad.getNombre()).append("\n");
            
            if (actividad.getDescripcion() != null && !actividad.getDescripcion().isEmpty()) {
                response.append("📄 <b>Descripción:</b> ").append(actividad.getDescripcion()).append("\n");
            }
            
            if (actividad.getMateria() != null) {
                response.append("📚 <b>Materia:</b> ").append(actividad.getMateria().getNombre()).append("\n");
            }
            
            response.append("\n");

            if (actividad.getRecursos() != null && !actividad.getRecursos().isEmpty()) {
                response.append("📎 <b>Recursos Disponibles:</b>\n\n");
                
                for (int i = 0; i < actividad.getRecursos().size(); i++) {
                    RecursoDTO recurso = actividad.getRecursos().get(i);
                    response.append("━━━━━━━━━━━━━━━━━━━━\n")
                           .append("📌 <b>Recurso ").append(i + 1).append("</b>\n");
                    
                    if (recurso.getNombre() != null && !recurso.getNombre().isEmpty()) {
                        response.append("📄 <b>Nombre:</b> ").append(recurso.getNombre()).append("\n");
                    }
                    
                    response.append("🔗 <b>Enlace Google Drive:</b>\n")
                           .append(recurso.getUrlGoogleDrive()).append("\n\n");
                }
            } else {
                response.append("📎 <b>Recursos:</b> No hay recursos disponibles para esta actividad.\n");
            }

            return response.toString();

        } catch (NumberFormatException e) {
            return "❌ El ID de la actividad debe ser un número.\n" +
                   "💡 Ejemplo: /actividad 1";
        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar la actividad: " + e.getMessage();
        }
    }

    private String handleMenuActividadesCommand(String messageText) {
        try {
            // Obtener todo el texto después del comando como nombre de materia
            String nombreMateria = extractParameter(messageText);
            if (nombreMateria.isEmpty()) {
                return "❌ Por favor, proporciona el nombre de la materia.\n" +
                       "💡 Ejemplo: /menuactividades Matemáticas\n" +
                       "💡 Ejemplo: /menuactividades Base de Datos";
            }

            List<ActividadDTO> actividades = actividadService.getActividadesPorNombreMateria(nombreMateria);

            if (actividades.isEmpty()) {
                return "📝 No se encontraron actividades para esta materia.";
            }

            StringBuilder response = new StringBuilder();
            
            if (!actividades.isEmpty() && actividades.get(0).getMateria() != null) {
                response.append("📚 <b>MATERIA: ").append(actividades.get(0).getMateria().getNombre().toUpperCase()).append("</b>\n");
            }
            
            response.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            for (int i = 0; i < actividades.size(); i++) {
                ActividadDTO actividad = actividades.get(i);
                response.append("📝 <b>ACTIVIDAD ").append(i + 1).append("</b>\n")
                       .append("🆔 ID: ").append(actividad.getId()).append("\n")
                       .append("📌 Nombre: ").append(actividad.getNombre()).append("\n");
                
                if (actividad.getDescripcion() != null && !actividad.getDescripcion().isEmpty()) {
                    response.append("📄 Descripción: ").append(actividad.getDescripcion()).append("\n");
                }
                
                response.append("\n");

                if (actividad.getRecursos() != null && !actividad.getRecursos().isEmpty()) {
                    response.append("   📎 <b>RECURSOS (").append(actividad.getRecursos().size()).append("):</b>\n");
                    
                    for (int j = 0; j < actividad.getRecursos().size(); j++) {
                        RecursoDTO recurso = actividad.getRecursos().get(j);
                        response.append("   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
                        
                        if (recurso.getNombre() != null && !recurso.getNombre().isEmpty()) {
                            response.append("   📌 <b>").append(recurso.getNombre()).append("</b>\n");
                        } else {
                            response.append("   📌 <b>Recurso ").append(j + 1).append("</b>\n");
                        }
                        
                        response.append("   🔗 ").append(recurso.getUrlGoogleDrive()).append("\n");
                        
                        if (j < actividad.getRecursos().size() - 1) {
                            response.append("\n");
                        }
                    }
                } else {
                    response.append("   📎 <i>No hay recursos disponibles</i>\n");
                }
                
                response.append("\n");
                
                if (i < actividades.size() - 1) {
                    response.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
                }
            }

            return response.toString();

        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al buscar las actividades: " + e.getMessage();
        }
    }

    /**
     * Extrae el parámetro después del comando.
     * Por ejemplo, de "/actividades Matemáticas I" extrae "Matemáticas I"
     */
    private String extractParameter(String messageText) {
        int spaceIndex = messageText.indexOf(' ');
        if (spaceIndex == -1 || spaceIndex >= messageText.length() - 1) {
            return "";
        }
        return messageText.substring(spaceIndex + 1).trim();
    }
}