-- ============================================
-- SCRIPT DE DATOS DE PRUEBA
-- Sistema de Gestión de Tutorías
-- ============================================
-- 
-- INSTRUCCIONES:
-- 1. Asegúrate de estar conectado a la base de datos 'tutoriasdb'
-- 2. Ejecuta este script completo
-- 3. Los datos se insertarán respetando las relaciones entre tablas
--
-- ============================================

-- Limpiar datos existentes (descomentar si quieres limpiar antes de insertar)
-- TRUNCATE TABLE "Tutoria" CASCADE;
-- TRUNCATE TABLE "Horario" CASCADE;
-- TRUNCATE TABLE "Tutor" CASCADE;
-- TRUNCATE TABLE "Estudiante" CASCADE;
-- TRUNCATE TABLE "CursoMateria" CASCADE;
-- TRUNCATE TABLE "Materia" CASCADE;
-- TRUNCATE TABLE "Curso" CASCADE;

-- ============================================
-- 1. CURSOS
-- ============================================
INSERT INTO "Curso" (nombre) VALUES
('Primer Año'),
('Segundo Año'),
('Tercer Año'),
('Cuarto Año')
ON CONFLICT DO NOTHING;

-- ============================================
-- 2. MATERIAS
-- ============================================
INSERT INTO "Materia" (nombre) VALUES
('Matemáticas I'),
('Matemáticas II'),
('Programación I'),
('Programación II'),
('Base de Datos'),
('Estructuras de Datos'),
('Algoritmos'),
('Ingeniería de Software')
ON CONFLICT DO NOTHING;

-- ============================================
-- 3. RELACIONES CURSO-MATERIA
-- ============================================
INSERT INTO "CursoMateria" ("cursoId", "materiaId") VALUES
-- Primer Año
(1, 1), -- Matemáticas I
(1, 3), -- Programación I
-- Segundo Año
(2, 2), -- Matemáticas II
(2, 4), -- Programación II
(2, 5), -- Base de Datos
-- Tercer Año
(3, 6), -- Estructuras de Datos
(3, 7), -- Algoritmos
-- Cuarto Año
(4, 8)  -- Ingeniería de Software
ON CONFLICT DO NOTHING;

-- ============================================
-- 4. ESTUDIANTES
-- ============================================
INSERT INTO "Estudiante" (cedula, nombre, "cursoId") VALUES
('1234567890', 'Juan Pérez', 1),
('0987654321', 'María González', 1),
('1122334455', 'Carlos Rodríguez', 2),
('2233445566', 'Ana Martínez', 2),
('3344556677', 'Luis Fernández', 3),
('4455667788', 'Laura Sánchez', 3),
('5566778899', 'Pedro López', 4),
('6677889900', 'Carmen Díaz', 1),
('7788990011', 'Roberto Jiménez', 2),
('8899001122', 'Isabel Moreno', 3)
ON CONFLICT (cedula) DO NOTHING;

-- ============================================
-- 5. TUTORES
-- ============================================
INSERT INTO "Tutor" (nombre, "materiaId") VALUES
('Prof. Roberto Silva', 1),   -- Matemáticas I
('Prof. Elena Morales', 2),    -- Matemáticas II
('Prof. Diego Ramírez', 3),   -- Programación I
('Prof. Sofía Herrera', 4),   -- Programación II
('Prof. Miguel Torres', 5),   -- Base de Datos
('Prof. Carmen Vega', 6),      -- Estructuras de Datos
('Prof. Andrés Castro', 7),   -- Algoritmos
('Prof. Patricia Ruiz', 8)     -- Ingeniería de Software
ON CONFLICT DO NOTHING;

-- ============================================
-- 6. HORARIOS DISPONIBLES
-- ============================================
-- Prof. Roberto Silva - Matemáticas I
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '09:00', '10:30', true, 1),
('Miércoles', '14:00', '15:30', true, 1),
('Viernes', '10:00', '11:30', true, 1);

-- Prof. Elena Morales - Matemáticas II
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '09:00', '10:30', true, 2),
('Jueves', '14:00', '15:30', true, 2),
('Sábado', '10:00', '11:30', true, 2);

-- Prof. Diego Ramírez - Programación I
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '11:00', '12:30', true, 3),
('Miércoles', '16:00', '17:30', true, 3),
('Viernes', '14:00', '15:30', true, 3);

-- Prof. Sofía Herrera - Programación II
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '11:00', '12:30', true, 4),
('Jueves', '16:00', '17:30', true, 4),
('Sábado', '14:00', '15:30', true, 4);

-- Prof. Miguel Torres - Base de Datos
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '15:00', '16:30', true, 5),
('Miércoles', '10:00', '11:30', true, 5),
('Viernes', '16:00', '17:30', true, 5);

-- Prof. Carmen Vega - Estructuras de Datos
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '15:00', '16:30', true, 6),
('Jueves', '10:00', '11:30', true, 6);

-- Prof. Andrés Castro - Algoritmos
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Lunes', '17:00', '18:30', true, 7),
('Viernes', '16:00', '17:30', true, 7);

-- Prof. Patricia Ruiz - Ingeniería de Software
INSERT INTO "Horario" ("diaSemana", "horaInicio", "horaFin", disponible, "tutorId") VALUES
('Martes', '17:00', '18:30', true, 8),
('Jueves', '15:00', '16:30', true, 8);

-- ============================================
-- 7. TUTORÍAS DE EJEMPLO (Opcional)
-- ============================================
-- Descomentar para crear tutorías de ejemplo
-- Nota: Esto marcará los horarios como no disponibles

-- INSERT INTO "Tutoria" ("estudianteId", "tutorId", "materiaId", "horarioId", "fechaCreacion") VALUES
-- (1, 1, 1, 1, CURRENT_DATE),
-- (2, 3, 3, 7, CURRENT_DATE),
-- (3, 2, 2, 4, CURRENT_DATE);

-- Actualizar horarios a no disponibles después de crear tutorías
-- UPDATE "Horario" SET disponible = false WHERE id IN (1, 7, 4);

-- ============================================
-- CONSULTAS DE VERIFICACIÓN
-- ============================================
-- Ejecuta estas consultas para verificar que los datos se insertaron correctamente:

-- Ver todos los cursos
-- SELECT * FROM "Curso";

-- Ver todas las materias
-- SELECT * FROM "Materia";

-- Ver relaciones curso-materia
-- SELECT c.nombre as curso, m.nombre as materia 
-- FROM "CursoMateria" cm
-- JOIN "Curso" c ON cm."cursoId" = c.id
-- JOIN "Materia" m ON cm."materiaId" = m.id;

-- Ver estudiantes con sus cursos
-- SELECT e.cedula, e.nombre, c.nombre as curso
-- FROM "Estudiante" e
-- LEFT JOIN "Curso" c ON e."cursoId" = c.id;

-- Ver tutores con sus materias
-- SELECT t.nombre as tutor, m.nombre as materia
-- FROM "Tutor" t
-- JOIN "Materia" m ON t."materiaId" = m.id;

-- Ver horarios disponibles
-- SELECT h."diaSemana", h."horaInicio", h."horaFin", t.nombre as tutor, m.nombre as materia
-- FROM "Horario" h
-- JOIN "Tutor" t ON h."tutorId" = t.id
-- JOIN "Materia" m ON t."materiaId" = m.id
-- WHERE h.disponible = true
-- ORDER BY h."diaSemana", h."horaInicio";

-- ============================================
-- FIN DEL SCRIPT
-- ============================================

