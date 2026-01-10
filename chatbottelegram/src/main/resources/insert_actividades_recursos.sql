-- ============================================
-- SCRIPT DE DATOS DE PRUEBA
-- Sistema de Gestión de Tutorías
-- Actividades y Recursos por Materia
-- ============================================
-- 
-- INSTRUCCIONES:
-- 1. Asegúrate de estar conectado a la base de datos 'tutoriasdb'
-- 2. Ejecuta este script después de insertar las materias
-- 3. Los datos se insertarán respetando las relaciones entre tablas
-- 4. Las URLs de Google Drive son ejemplos - reemplázalas con URLs reales
--
-- ============================================

-- Limpiar datos existentes (descomentar si quieres limpiar antes de insertar)
-- DELETE FROM "Recurso";
-- DELETE FROM "Actividad";

-- Resetear secuencias (opcional, descomentar si quieres resetear los IDs)
-- ALTER SEQUENCE "Actividad_id_seq" RESTART WITH 1;
-- ALTER SEQUENCE "Recurso_id_seq" RESTART WITH 1;

-- ============================================
-- ACTIVIDADES Y RECURSOS POR MATERIA
-- ============================================

-- ============================================
-- MATEMÁTICAS I (ID: 1)
-- ============================================

-- Actividad 1: Tarea de Álgebra
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Tarea de Álgebra', 'Resolver ejercicios de ecuaciones lineales y cuadráticas. Entregar antes del viernes.', 1);

-- Recursos para Tarea de Álgebra
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/1a2b3c4d5e6f7g8h9i0j/view?usp=sharing', 'Guía de ejercicios de álgebra', (SELECT id FROM actividad WHERE nombre = 'Tarea de Álgebra' AND materia_id = 1)),
                                                                 ('https://drive.google.com/file/d/9z8y7x6w5v4u3t2s1r0q/view?usp=sharing', 'Solucionario de ejercicios', (SELECT id FROM actividad WHERE nombre = 'Tarea de Álgebra' AND materia_id = 1)),
                                                                 ('https://drive.google.com/file/d/5k4j3h2g1f0e9d8c7b6a/view?usp=sharing', 'Video explicativo - Ecuaciones lineales', (SELECT id FROM actividad WHERE nombre = 'Tarea de Álgebra' AND materia_id = 1));

-- Actividad 2: Examen Parcial
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Examen Parcial - Unidad 1', 'Evaluación sobre álgebra básica, funciones y gráficas. Duración: 90 minutos.', 1);

-- Recursos para Examen Parcial
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/3m2n1o0p9q8r7s6t5u4v/view?usp=sharing', 'Guía de estudio para el examen', (SELECT id FROM actividad WHERE nombre = 'Examen Parcial - Unidad 1' AND materia_id = 1)),
                                                                 ('https://drive.google.com/file/d/7w6x5y4z3a2b1c0d9e8f/view?usp=sharing', 'Exámenes anteriores resueltos', (SELECT id FROM actividad WHERE nombre = 'Examen Parcial - Unidad 1' AND materia_id = 1));

-- Actividad 3: Proyecto de Funciones
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Proyecto: Análisis de Funciones', 'Crear un análisis completo de una función real, incluyendo dominio, rango, asíntotas y gráfica.', 1);

-- Recursos para Proyecto de Funciones
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/2h3i4j5k6l7m8n9o0p1/view?usp=sharing', 'Plantilla del proyecto', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Análisis de Funciones' AND materia_id = 1)),
                                                                 ('https://drive.google.com/file/d/8q7r6s5t4u3v2w1x0y9z/view?usp=sharing', 'Ejemplos de proyectos anteriores', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Análisis de Funciones' AND materia_id = 1));

-- ============================================
-- MATEMÁTICAS II (ID: 2)
-- ============================================

-- Actividad 1: Tarea de Cálculo Diferencial
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Tarea de Cálculo Diferencial', 'Resolver problemas de límites, derivadas y aplicaciones de derivadas.', 2);

-- Recursos para Tarea de Cálculo Diferencial
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/4c5d6e7f8g9h0i1j2k3l/view?usp=sharing', 'Problemas propuestos de cálculo', (SELECT id FROM actividad WHERE nombre = 'Tarea de Cálculo Diferencial' AND materia_id = 2)),
                                                                 ('https://drive.google.com/file/d/1m2n3o4p5q6r7s8t9u0/view?usp=sharing', 'Formulario de derivadas', (SELECT id FROM actividad WHERE nombre = 'Tarea de Cálculo Diferencial' AND materia_id = 2));

-- Actividad 2: Laboratorio de Integrales
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Laboratorio de Integrales', 'Práctica de integración por partes, sustitución y fracciones parciales.', 2);

-- Recursos para Laboratorio de Integrales
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/5v6w7x8y9z0a1b2c3d4e/view?usp=sharing', 'Guía de laboratorio', (SELECT id FROM actividad WHERE nombre = 'Laboratorio de Integrales' AND materia_id = 2)),
                                                                 ('https://drive.google.com/file/d/9f0e1d2c3b4a5z6y7x8w/view?usp=sharing', 'Software recomendado para gráficas', (SELECT id FROM actividad WHERE nombre = 'Laboratorio de Integrales' AND materia_id = 2));

-- ============================================
-- PROGRAMACIÓN I (ID: 3)
-- ============================================

-- Actividad 1: Ejercicios de Programación Básica
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Ejercicios de Programación Básica', 'Resolver 10 ejercicios de programación usando variables, condicionales y ciclos.', 3);

-- Recursos para Ejercicios de Programación Básica
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/6g7h8i9j0k1l2m3n4o5p/view?usp=sharing', 'Lista de ejercicios', (SELECT id FROM actividad WHERE nombre = 'Ejercicios de Programación Básica' AND materia_id = 3)),
                                                                 ('https://drive.google.com/file/d/2q3r4s5t6u7v8w9x0y1z/view?usp=sharing', 'Plantillas de código', (SELECT id FROM actividad WHERE nombre = 'Ejercicios de Programación Básica' AND materia_id = 3)),
                                                                 ('https://drive.google.com/file/d/8a9b0c1d2e3f4g5h6i7j/view?usp=sharing', 'Guía de buenas prácticas', (SELECT id FROM actividad WHERE nombre = 'Ejercicios de Programación Básica' AND materia_id = 3));

-- Actividad 2: Proyecto Final - Calculadora
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Proyecto Final: Calculadora', 'Desarrollar una calculadora completa con operaciones básicas y funciones avanzadas. Usar Java.', 3);

-- Recursos para Proyecto Final - Calculadora
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/3k4l5m6n7o8p9q0r1s2t/view?usp=sharing', 'Especificaciones del proyecto', (SELECT id FROM actividad WHERE nombre = 'Proyecto Final: Calculadora' AND materia_id = 3)),
                                                                 ('https://drive.google.com/file/d/7u8v9w0x1y2z3a4b5c6d/view?usp=sharing', 'Ejemplo de interfaz gráfica', (SELECT id FROM actividad WHERE nombre = 'Proyecto Final: Calculadora' AND materia_id = 3)),
                                                                 ('https://drive.google.com/file/d/1e2f3g4h5i6j7k8l9m0n/view?usp=sharing', 'Rúbrica de evaluación', (SELECT id FROM actividad WHERE nombre = 'Proyecto Final: Calculadora' AND materia_id = 3));

-- Actividad 3: Taller de Depuración
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Taller de Depuración', 'Identificar y corregir errores en código proporcionado. Trabajo en parejas.', 3);

-- Recursos para Taller de Depuración
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/4o5p6q7r8s9t0u1v2w3x/view?usp=sharing', 'Código con errores', (SELECT id FROM actividad WHERE nombre = 'Taller de Depuración' AND materia_id = 3)),
                                                                 ('https://drive.google.com/file/d/0y1z2a3b4c5d6e7f8g9h/view?usp=sharing', 'Guía de técnicas de depuración', (SELECT id FROM actividad WHERE nombre = 'Taller de Depuración' AND materia_id = 3));

-- ============================================
-- PROGRAMACIÓN II (ID: 4)
-- ============================================

-- Actividad 1: Trabajo con Objetos y Clases
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Trabajo con Objetos y Clases', 'Implementar un sistema de gestión usando programación orientada a objetos. Crear al menos 5 clases.', 4);

-- Recursos para Trabajo con Objetos y Clases
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/5i6j7k8l9m0n1o2p3q4r/view?usp=sharing', 'Diagrama de clases requerido', (SELECT id FROM actividad WHERE nombre = 'Trabajo con Objetos y Clases' AND materia_id = 4)),
                                                                 ('https://drive.google.com/file/d/9s0t1u2v3w4x5y6z7a8b/view?usp=sharing', 'Ejemplos de implementación', (SELECT id FROM actividad WHERE nombre = 'Trabajo con Objetos y Clases' AND materia_id = 4));

-- Actividad 2: Proyecto: Sistema de Biblioteca
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Proyecto: Sistema de Biblioteca', 'Desarrollar un sistema completo de gestión de biblioteca con interfaz gráfica y persistencia de datos.', 4);

-- Recursos para Proyecto: Sistema de Biblioteca
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/6c7d8e9f0g1h2i3j4k5l/view?usp=sharing', 'Documento de requerimientos', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Sistema de Biblioteca' AND materia_id = 4)),
                                                                 ('https://drive.google.com/file/d/2m3n4o5p6q7r8s9t0u1/view?usp=sharing', 'Base de datos de ejemplo', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Sistema de Biblioteca' AND materia_id = 4)),
                                                                 ('https://drive.google.com/file/d/8v9w0x1y2z3a4b5c6d7/view?usp=sharing', 'Presentación del proyecto', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Sistema de Biblioteca' AND materia_id = 4));

-- ============================================
-- BASE DE DATOS (ID: 5)
-- ============================================

-- Actividad 1: Diseño de Base de Datos
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Diseño de Base de Datos', 'Diseñar el modelo entidad-relación y el modelo relacional para un sistema de e-commerce.', 5);

-- Recursos para Diseño de Base de Datos
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/7e8f9g0h1i2j3k4l5m6n/view?usp=sharing', 'Plantilla de diagrama ER', (SELECT id FROM actividad WHERE nombre = 'Diseño de Base de Datos' AND materia_id = 5)),
                                                                 ('https://drive.google.com/file/d/3o4p5q6r7s8t9u0v1w2/view?usp=sharing', 'Herramientas recomendadas (MySQL Workbench, Draw.io)', (SELECT id FROM actividad WHERE nombre = 'Diseño de Base de Datos' AND materia_id = 5)),
                                                                 ('https://drive.google.com/file/d/9x0y1z2a3b4c5d6e7f8/view?usp=sharing', 'Ejemplos de normalización', (SELECT id FROM actividad WHERE nombre = 'Diseño de Base de Datos' AND materia_id = 5));

-- Actividad 2: Consultas SQL Avanzadas
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Consultas SQL Avanzadas', 'Realizar 15 consultas complejas usando JOINs, subconsultas, funciones agregadas y vistas.', 5);

-- Recursos para Consultas SQL Avanzadas
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/8g9h0i1j2k3l4m5n6o7p/view?usp=sharing', 'Script de base de datos de prueba', (SELECT id FROM actividad WHERE nombre = 'Consultas SQL Avanzadas' AND materia_id = 5)),
                                                                 ('https://drive.google.com/file/d/4q5r6s7t8u9v0w1x2y3z/view?usp=sharing', 'Lista de consultas a realizar', (SELECT id FROM actividad WHERE nombre = 'Consultas SQL Avanzadas' AND materia_id = 5)),
                                                                 ('https://drive.google.com/file/d/0a1b2c3d4e5f6g7h8i9j/view?usp=sharing', 'Soluciones de ejemplo', (SELECT id FROM actividad WHERE nombre = 'Consultas SQL Avanzadas' AND materia_id = 5));

-- Actividad 3: Proyecto: Base de Datos para Hospital
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Proyecto: Base de Datos para Hospital', 'Crear una base de datos completa para un sistema hospitalario con triggers, procedimientos almacenados y vistas.', 5);

-- Recursos para Proyecto: Base de Datos para Hospital
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/1k2l3m4n5o6p7q8r9s0t/view?usp=sharing', 'Especificaciones del sistema hospitalario', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Base de Datos para Hospital' AND materia_id = 5)),
                                                                 ('https://drive.google.com/file/d/5u6v7w8x9y0z1a2b3c4d/view?usp=sharing', 'Scripts de creación de tablas', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Base de Datos para Hospital' AND materia_id = 5));

-- ============================================
-- ESTRUCTURAS DE DATOS (ID: 6)
-- ============================================

-- Actividad 1: Implementación de Listas Enlazadas
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Implementación de Listas Enlazadas', 'Implementar una lista enlazada simple y doble con todas sus operaciones básicas.', 6);

-- Recursos para Implementación de Listas Enlazadas
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/2e3f4g5h6i7j8k9l0m1n/view?usp=sharing', 'Especificación de la interfaz', (SELECT id FROM actividad WHERE nombre = 'Implementación de Listas Enlazadas' AND materia_id = 6)),
                                                                 ('https://drive.google.com/file/d/6o7p8q9r0s1t2u3v4w5x/view?usp=sharing', 'Casos de prueba', (SELECT id FROM actividad WHERE nombre = 'Implementación de Listas Enlazadas' AND materia_id = 6));

-- Actividad 2: Árboles Binarios
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Árboles Binarios', 'Implementar un árbol binario de búsqueda con operaciones de inserción, eliminación y recorridos.', 6);

-- Recursos para Árboles Binarios
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/3h4i5j6k7l8m9n0o1p2q/view?usp=sharing', 'Teoría de árboles binarios', (SELECT id FROM actividad WHERE nombre = 'Árboles Binarios' AND materia_id = 6)),
                                                                 ('https://drive.google.com/file/d/7r8s9t0u1v2w3x4y5z6a/view?usp=sharing', 'Visualizador de árboles', (SELECT id FROM actividad WHERE nombre = 'Árboles Binarios' AND materia_id = 6)),
                                                                 ('https://drive.google.com/file/d/1b2c3d4e5f6g7h8i9j0k/view?usp=sharing', 'Ejercicios adicionales', (SELECT id FROM actividad WHERE nombre = 'Árboles Binarios' AND materia_id = 6));

-- ============================================
-- ALGORITMOS (ID: 7)
-- ============================================

-- Actividad 1: Análisis de Complejidad
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Análisis de Complejidad', 'Analizar la complejidad temporal y espacial de diferentes algoritmos. Presentar análisis detallado.', 7);

-- Recursos para Análisis de Complejidad
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/4i5j6k7l8m9n0o1p2q3r/view?usp=sharing', 'Guía de notación Big-O', (SELECT id FROM actividad WHERE nombre = 'Análisis de Complejidad' AND materia_id = 7)),
                                                                 ('https://drive.google.com/file/d/8s9t0u1v2w3x4y5z6a7b/view?usp=sharing', 'Algoritmos para analizar', (SELECT id FROM actividad WHERE nombre = 'Análisis de Complejidad' AND materia_id = 7));

-- Actividad 2: Implementación de Algoritmos de Ordenamiento
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Implementación de Algoritmos de Ordenamiento', 'Implementar y comparar el rendimiento de diferentes algoritmos de ordenamiento: Bubble Sort, Quick Sort, Merge Sort.', 7);

-- Recursos para Implementación de Algoritmos de Ordenamiento
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/5j6k7l8m9n0o1p2q3r4s/view?usp=sharing', 'Pseudocódigo de los algoritmos', (SELECT id FROM actividad WHERE nombre = 'Implementación de Algoritmos de Ordenamiento' AND materia_id = 7)),
                                                                 ('https://drive.google.com/file/d/9t0u1v2w3x4y5z6a7b8c/view?usp=sharing', 'Plantilla para pruebas de rendimiento', (SELECT id FROM actividad WHERE nombre = 'Implementación de Algoritmos de Ordenamiento' AND materia_id = 7)),
                                                                 ('https://drive.google.com/file/d/2c3d4e5f6g7h8i9j0k1l/view?usp=sharing', 'Visualizaciones animadas', (SELECT id FROM actividad WHERE nombre = 'Implementación de Algoritmos de Ordenamiento' AND materia_id = 7));

-- Actividad 3: Proyecto: Algoritmo de Búsqueda
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Proyecto: Algoritmo de Búsqueda', 'Diseñar e implementar un algoritmo de búsqueda eficiente para un problema específico. Documentar el proceso.', 7);

-- Recursos para Proyecto: Algoritmo de Búsqueda
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/6k7l8m9n0o1p2q3r4s5t/view?usp=sharing', 'Lista de problemas propuestos', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Algoritmo de Búsqueda' AND materia_id = 7)),
                                                                 ('https://drive.google.com/file/d/0u1v2w3x4y5z6a7b8c9d/view?usp=sharing', 'Plantilla de documentación', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Algoritmo de Búsqueda' AND materia_id = 7));

-- ============================================
-- INGENIERÍA DE SOFTWARE (ID: 8)
-- ============================================

-- Actividad 1: Diagramas UML
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Diagramas UML', 'Crear diagramas de casos de uso, clases, secuencia y actividad para un sistema de gestión académica.', 8);

-- Recursos para Diagramas UML
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/7l8m9n0o1p2q3r4s5t6u/view?usp=sharing', 'Guía de diagramas UML', (SELECT id FROM actividad WHERE nombre = 'Diagramas UML' AND materia_id = 8)),
                                                                 ('https://drive.google.com/file/d/1v2w3x4y5z6a7b8c9d0e/view?usp=sharing', 'Herramientas recomendadas (Lucidchart, PlantUML)', (SELECT id FROM actividad WHERE nombre = 'Diagramas UML' AND materia_id = 8)),
                                                                 ('https://drive.google.com/file/d/5d6e7f8g9h0i1j2k3l4m/view?usp=sharing', 'Ejemplos de diagramas', (SELECT id FROM actividad WHERE nombre = 'Diagramas UML' AND materia_id = 8));

-- Actividad 2: Proyecto: Documento de Requerimientos
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Proyecto: Documento de Requerimientos', 'Elaborar un documento completo de requerimientos funcionales y no funcionales para un sistema de software.', 8);

-- Recursos para Proyecto: Documento de Requerimientos
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/8m9n0o1p2q3r4s5t6u7v/view?usp=sharing', 'Plantilla IEEE 830', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Documento de Requerimientos' AND materia_id = 8)),
                                                                 ('https://drive.google.com/file/d/2w3x4y5z6a7b8c9d0e1f/view?usp=sharing', 'Ejemplos de documentos', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Documento de Requerimientos' AND materia_id = 8)),
                                                                 ('https://drive.google.com/file/d/6e7f8g9h0i1j2k3l4m5n/view?usp=sharing', 'Guía de buenas prácticas', (SELECT id FROM actividad WHERE nombre = 'Proyecto: Documento de Requerimientos' AND materia_id = 8));

-- Actividad 3: Testing y Control de Calidad
INSERT INTO actividad (nombre, descripcion, materia_id) VALUES
    ('Testing y Control de Calidad', 'Crear un plan de pruebas completo y ejecutar casos de prueba para un módulo de software.', 8);

-- Recursos para Testing y Control de Calidad
INSERT INTO recurso (url_google_drive, nombre, actividad_id) VALUES
                                                                 ('https://drive.google.com/file/d/9n0o1p2q3r4s5t6u7v8w/view?usp=sharing', 'Plantilla de casos de prueba', (SELECT id FROM actividad WHERE nombre = 'Testing y Control de Calidad' AND materia_id = 8)),
                                                                 ('https://drive.google.com/file/d/3x4y5z6a7b8c9d0e1f2g/view?usp=sharing', 'Herramientas de testing (JUnit, Selenium)', (SELECT id FROM actividad WHERE nombre = 'Testing y Control de Calidad' AND materia_id = 8));

-- ============================================
-- CONSULTAS DE VERIFICACIÓN
-- ============================================
-- Ejecuta estas consultas para verificar que los datos se insertaron correctamente:

-- Ver todas las actividades con sus materias
-- SELECT a.id, a.nombre, a.descripcion, m.nombre as materia
-- FROM "Actividad" a
-- JOIN "Materia" m ON a.materia_id = m.id
-- ORDER BY m.nombre, a.nombre;

-- Ver todas las actividades con el número de recursos
-- SELECT a.id, a.nombre, m.nombre as materia, COUNT(r.id) as num_recursos
-- FROM "Actividad" a
-- JOIN "Materia" m ON a.materia_id = m.id
-- LEFT JOIN "Recurso" r ON a.id = r.actividad_id
-- GROUP BY a.id, a.nombre, m.nombre
-- ORDER BY m.nombre, a.nombre;

-- Ver todos los recursos con sus actividades
-- SELECT r.id, r.nombre, r.url_google_drive, a.nombre as actividad, m.nombre as materia
-- FROM "Recurso" r
-- JOIN "Actividad" a ON r.actividad_id = a.id
-- JOIN "Materia" m ON a.materia_id = m.id
-- ORDER BY m.nombre, a.nombre, r.nombre;

-- Contar actividades por materia
-- SELECT m.nombre as materia, COUNT(a.id) as total_actividades
-- FROM "Materia" m
-- LEFT JOIN "Actividad" a ON m.id = a.materia_id
-- GROUP BY m.id, m.nombre
-- ORDER BY m.nombre;

-- Contar recursos por materia
-- SELECT m.nombre as materia, COUNT(r.id) as total_recursos
-- FROM "Materia" m
-- LEFT JOIN "Actividad" a ON m.id = a.materia_id
-- LEFT JOIN "Recurso" r ON a.id = r.actividad_id
-- GROUP BY m.id, m.nombre
-- ORDER BY m.nombre;

-- ============================================
-- FIN DEL SCRIPT
-- ============================================

