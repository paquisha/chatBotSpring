package com.amaru.chatbottelegram.bot;

import com.amaru.chatbottelegram.dto.*;
import com.amaru.chatbottelegram.exception.NotFoundException;
import com.amaru.chatbottelegram.service.IEstudianteService;
import com.amaru.chatbottelegram.service.IHorarioService;
import com.amaru.chatbottelegram.service.IMateriaService;
import com.amaru.chatbottelegram.service.ITutoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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

    public String handleCommand(String messageText, Long chatId, String userName) {
        String command = messageText.split(" ")[0].toLowerCase();

        switch (command) {
            case "/start":
                return getWelcomeMessage(userName);
            
            case "/help":
            case "/ayuda":
                return getHelpMessage();
            
            case "/estudiante":
                return handleEstudianteCommand(messageText);
            
            case "/materias":
                return handleMateriasCommand(messageText);

            case "/horario":
                return handleHorariosPorTutorCommand(messageText);
            
            case "/horariosmateria":
            case "/horarios":
                return handleHorariosPorMateriaCommand(messageText);
            
            case "/creartutoria":
                return handleCrearTutoriaCommand(messageText);
            
            default:
                return "❓ Comando no reconocido. Usa /help para ver los comandos disponibles.";
        }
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
               "/horario [materiaId] - Listar horarios disponibles por materia\n" +
               "/horariosmateria [materiaId] - Listar horarios completos por materia\n" +
               "/creartutoria [cédula] [materiaId] [horarioId] - Crear una tutoría\n\n" +
               "💡 <i>Ejemplo: /estudiante 1234567890</i>\n" +
               "💡 <i>Ejemplo: /horariosmateria 3</i>";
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

    private String handleCrearTutoriaCommand(String messageText) {
        try {
            String[] parts = messageText.split(" ");
            if (parts.length < 4) {
                return "❌ Por favor, proporciona todos los parámetros.\n" +
                       "💡 Ejemplo: /creartutoria [cédula] [materiaId] [horarioId]\n" +
                       "💡 Ejemplo: /creartutoria 1234567890 1 1";
            }

            String cedula = parts[1];
            Long materiaId = Long.parseLong(parts[2]);
            Long horarioId = Long.parseLong(parts[3]);

            CrearTutoriaDTO crearTutoriaDTO = CrearTutoriaDTO.builder()
                    .cedula(cedula)
                    .materiaId(materiaId)
                    .horarioId(horarioId)
                    .build();

            TutoriaDTO tutoria = tutoriaService.crearTutoria(crearTutoriaDTO);

            return "✅ <b>Tutoría creada exitosamente!</b>\n\n" +
                   "🆔 <b>ID Tutoría:</b> " + tutoria.getId() + "\n" +
                   "👤 <b>Estudiante:</b> " + tutoria.getEstudiante().getNombre() + "\n" +
                   "👨‍🏫 <b>Tutor:</b> " + tutoria.getTutor().getNombre() + "\n" +
                   "📚 <b>Materia:</b> " + tutoria.getMateria().getNombre() + "\n" +
                   "📅 <b>Fecha Creación:</b> " + tutoria.getFechaCreacion() + "\n";

        } catch (NumberFormatException e) {
            return "❌ Los IDs de materia y horario deben ser números.\n" +
                   "💡 Ejemplo: /creartutoria 1234567890 1 1";
        } catch (NotFoundException e) {
            return "❌ " + e.getMessage();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "❌ " + e.getMessage();
        } catch (Exception e) {
            return "❌ Error al crear la tutoría: " + e.getMessage();
        }
    }

    private String handleHorariosPorTutorCommand(String messageText) {
        try{
            String[] parts = messageText.split(" ");
            if (parts.length < 2) {
                return "❌ Por favor, proporciona el ID de la materia.\n" +
                        "💡 Ejemplo: /horario 1";
            }

            Long materiaId = Long.parseLong(parts[1]);
            List<HorarioDisponibleDTO> horarios = horarioService.getHorariosPorTutor(materiaId);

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

        }catch (NumberFormatException e){
            return "❌ El ID de la materia debe ser un número.\n" +
                   "💡 Ejemplo: /horario 1";
        } catch (Exception e) {
            return "❌ Error al buscar los horarios: " + e.getMessage();
        }
    }

    private String handleHorariosPorMateriaCommand(String messageText) {
        try {
            String[] parts = messageText.split(" ");
            if (parts.length < 2) {
                return "❌ Por favor, proporciona el ID de la materia.\n" +
                       "💡 Ejemplo: /horariosmateria 3";
            }

            Long materiaId = Long.parseLong(parts[1]);
            List<HorarioCompletoDTO> horarios = horarioService.getHorariosCompletosPorMateria(materiaId);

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

        } catch (NumberFormatException e) {
            return "❌ El ID de la materia debe ser un número.\n" +
                   "💡 Ejemplo: /horariosmateria 3";
        } catch (Exception e) {
            return "❌ Error al buscar los horarios: " + e.getMessage();
        }
    }
}