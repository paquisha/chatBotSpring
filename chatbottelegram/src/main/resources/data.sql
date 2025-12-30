-- Script de datos de prueba para el sistema de tutorías
-- Base de datos: tutoriasdb

-- Limpiar datos existentes (opcional, descomentar si quieres limpiar antes de insertar)
-- DELETE FROM "Tutoria";
-- DELETE FROM "Horario";
-- DELETE FROM "Tutor";
-- DELETE FROM "Estudiante";
-- DELETE FROM "CursoMateria";
-- DELETE FROM "Materia";
-- DELETE FROM "Curso";

-- Resetear secuencias (opcional, descomentar si quieres resetear los IDs)
-- ALTER SEQUENCE "Curso_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "Materia_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "CursoMateria_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "Estudiante_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "Tutor_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "Horario_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "Tutoria_id_seq" RESTART WITH 1;

-- ============================================
-- 1. INSERTAR CURSOS
-- ============================================
INSERT INTO "Curso" (nombre) VALUES
('Primer Año'),
('Segundo Año'),
('Tercer Año'),
('Cuarto Año');

-- ============================================
-- 2. INSERTAR MATERIAS
-- ============================================
INSERT INTO "Materia" (nombre) VALUES
('Matemáticas I'),
('Matemáticas II'),
('Programación I'),
('Programación II'),
('Base de Datos'),
('Estructuras de Datos'),
('Algoritmos'),
('Ingeniería de Software');

-- ============================================
-- 3. INSERTAR RELACIONES CURSO-MATERIA
-- ============================================
-- Primer Año
INSERT INTO "CursoMateria" ("cursoId", "materiaId") VALUES
(1, 1), -- Primer Año - Matemáticas I
(1, 3); -- Primer Año - Programación I

-- Segundo Año
INSERT INTO "CursoMateria" ("cursoId", "materiaId") VALUES
(2, 2), -- Segundo Año - Matemáticas II
(2, 4), -- Segundo Año - Programación II
(2, 5); -- Segundo Año - Base de Datos

-- Tercer Año
INSERT INTO "CursoMateria" ("cursoId", "materiaId") VALUES
(3, 6), -- Tercer Año - Estructuras de Datos
(3, 7); -- Tercer Año - Algoritmos

-- Cuarto Año
INSERT INTO "CursoMateria" ("cursoId", "materiaId") VALUES
(4, 8); -- Cuarto Año - Ingeniería de Software

-- ============================================
-- 4. INSERTAR ESTUDIANTES
-- ============================================
INSERT INTO "Estudiante" (cedula, nombre, "cursoId") VALUES
('1234567890', 'Juan Pérez', 1),
('0987654321', 'María González', 1),
('1122334455', 'Carlos Rodríguez', 2),
('2233445566', 'Ana Martínez', 2),
('3344556677', 'Luis Fernández', 3),
('4455667788', 'Laura Sánchez', 3),
('5566778899', 'Pedro López', 4);

-- ============================================
-- 5. INSERTAR TUTORES
-- ============================================
INSERT INTO "Tutor" (nombre, "materiaId") VALUES
('Prof. Roberto Silva', 1),  -- Matemáticas I
('Prof. Elena Morales', 2),  -- Matemáticas II
('Prof. Diego Ramírez', 3),  -- Programación I
('Prof. Sofía Herrera', 4),  -- Programación II
('Prof. Miguel Torres', 5),  -- Base de Datos
('Prof. Carmen Vega', 6),     -- Estructuras de Datos
('Prof. Andrés Castro', 7),   -- Algoritmos
('Prof. Patricia Ruiz', 8);  -- Ingeniería de Software

-- ============================================
-- 6. INSERTAR HORARIOS
-- ============================================
-- Horarios del Prof. Roberto Silva (Matemáticas I)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '09:00', '10:30', true, 1),
('Miércoles', '14:00', '15:30', true, 1),
('Viernes', '10:00', '11:30', true, 1);

-- Horarios del Prof. Elena Morales (Matemáticas II)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '09:00', '10:30', true, 2),
('Jueves', '14:00', '15:30', true, 2),
('Sábado', '10:00', '11:30', true, 2);

-- Horarios del Prof. Diego Ramírez (Programación I)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '11:00', '12:30', true, 3),
('Miércoles', '16:00', '17:30', true, 3),
('Viernes', '14:00', '15:30', true, 3);

-- Horarios del Prof. Sofía Herrera (Programación II)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '11:00', '12:30', true, 4),
('Jueves', '16:00', '17:30', true, 4);

-- Horarios del Prof. Miguel Torres (Base de Datos)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '15:00', '16:30', true, 5),
('Miércoles', '10:00', '11:30', true, 5);

-- Horarios del Prof. Carmen Vega (Estructuras de Datos)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '15:00', '16:30', true, 6),
('Jueves', '10:00', '11:30', true, 6);

-- Horarios del Prof. Andrés Castro (Algoritmos)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '17:00', '18:30', true, 7),
('Viernes', '16:00', '17:30', true, 7);

-- Horarios del Prof. Patricia Ruiz (Ingeniería de Software)
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '17:00', '18:30', true, 8),
('Jueves', '15:00', '16:30', true, 8);

-- ============================================
-- 7. INSERTAR TUTORÍAS (OPCIONAL - Ejemplos)
-- ============================================
-- Ejemplo: Juan Pérez tiene una tutoría de Matemáticas I
-- INSERT INTO "Tutoria" ("estudianteId", "tutorId", "materiaId", "horarioId", "fechaCreacion") VALUES
-- (1, 1, 1, 1, CURRENT_DATE);

-- Ejemplo: María González tiene una tutoría de Programación I
-- INSERT INTO "Tutoria" ("estudianteId", "tutorId", "materiaId", "horarioId", "fechaCreacion") VALUES
-- (2, 3, 3, 7, CURRENT_DATE);

-- Nota: Descomentar las líneas anteriores si quieres insertar tutorías de ejemplo
-- Recuerda actualizar el campo 'disponible' del horario a false después de crear una tutoría

-- ============================================
-- VERIFICACIÓN DE DATOS INSERTADOS
-- ============================================
-- Puedes ejecutar estas consultas para verificar los datos:

-- SELECT COUNT(*) as total_cursos FROM "Curso";
-- SELECT COUNT(*) as total_materias FROM "Materia";
-- SELECT COUNT(*) as total_curso_materia FROM "CursoMateria";
-- SELECT COUNT(*) as total_estudiantes FROM "Estudiante";
-- SELECT COUNT(*) as total_tutores FROM "Tutor";
-- SELECT COUNT(*) as total_horarios FROM "Horario";
-- SELECT COUNT(*) as total_tutorias FROM "Tutoria";

