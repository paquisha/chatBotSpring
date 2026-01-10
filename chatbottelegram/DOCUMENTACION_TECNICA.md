# Documentación Técnica
## Sistema de Gestión de Tutorías con Bot de Telegram

**Versión:** 1.0.0  
**Fecha:** 2024  
**Autor:** Sistema de Tutorías UTM

---

## Tabla de Contenidos

1. [Introducción](#introducción)
2. [Arquitectura del Sistema](#arquitectura-del-sistema)
3. [Tecnologías Utilizadas](#tecnologías-utilizadas)
4. [Estructura del Proyecto](#estructura-del-proyecto)
5. [Modelo de Datos](#modelo-de-datos)
6. [API REST](#api-rest)
7. [Bot de Telegram](#bot-de-telegram)
8. [Configuración](#configuración)
9. [Instalación y Despliegue](#instalación-y-despliegue)
10. [Uso del Sistema](#uso-del-sistema)

---

## Introducción

### Descripción General

El **Sistema de Gestión de Tutorías** es una aplicación web desarrollada en Spring Boot que permite gestionar tutorías académicas entre estudiantes y tutores. El sistema incluye:

- **API REST** para integración con otros sistemas
- **Bot de Telegram** para interacción directa con usuarios
- **Base de datos PostgreSQL** para persistencia de datos
- **Documentación Swagger/OpenAPI** para facilitar el desarrollo

### Objetivos del Sistema

- Gestionar estudiantes, tutores, materias y cursos
- Asignar horarios de tutoría disponibles
- Crear y gestionar tutorías entre estudiantes y tutores
- Gestionar actividades académicas por materia
- Asociar recursos (enlaces a Google Drive) a las actividades
- Proporcionar acceso mediante API REST y Bot de Telegram
- Mantener un registro de todas las tutorías realizadas

---

## Arquitectura del Sistema

### Patrón de Arquitectura

El sistema sigue una **arquitectura en capas (Layered Architecture)** con las siguientes capas:

```
┌─────────────────────────────────────┐
│     Capa de Presentación             │
│  - REST Controllers                  │
│  - Telegram Bot                      │
└─────────────────────────────────────┘
           ↓
┌─────────────────────────────────────┐
│     Capa de Servicios               │
│  - Business Logic                   │
│  - Validaciones                     │
└─────────────────────────────────────┘
           ↓
┌─────────────────────────────────────┐
│     Capa de Acceso a Datos          │
│  - Repositories (JPA)              │
│  - Entities/Models                  │
└─────────────────────────────────────┘
           ↓
┌─────────────────────────────────────┐
│     Base de Datos                   │
│  - PostgreSQL                       │
└─────────────────────────────────────┘
```

### Componentes Principales

1. **Controllers**: Manejan las peticiones HTTP y las interacciones del bot
2. **Services**: Contienen la lógica de negocio
3. **Repositories**: Acceso a datos mediante JPA
4. **Models/Entities**: Representación de las entidades de negocio
5. **DTOs**: Objetos de transferencia de datos
6. **Mappers**: Conversión entre entidades y DTOs

---

## Tecnologías Utilizadas

### Backend

- **Java 21**: Lenguaje de programación
- **Spring Boot 4.0.0**: Framework principal
- **Spring Data JPA**: Persistencia de datos
- **Spring Web MVC**: API REST
- **Hibernate**: ORM (Object-Relational Mapping)

### Base de Datos

- **PostgreSQL**: Sistema de gestión de bases de datos relacional

### Librerías Adicionales

- **Lombok**: Reducción de código boilerplate
- **SpringDoc OpenAPI 2.3.0**: Documentación de API (Swagger)
- **TelegramBots Spring Boot Starter 6.9.7.1**: Integración con Telegram
- **Spring Boot Validation**: Validación de datos

### Herramientas de Desarrollo

- **Maven**: Gestión de dependencias y construcción
- **Git**: Control de versiones

---

## Estructura del Proyecto

```
chatbottelegram/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/amaru/chatbottelegram/
│   │   │       ├── bot/                    # Bot de Telegram
│   │   │       │   ├── BotCommandHandler.java
│   │   │       │   ├── BotConfig.java
│   │   │       │   └── TelegramBot.java
│   │   │       ├── config/                 # Configuraciones
│   │   │       │   └── OpenApiConfig.java
│   │   │       ├── controller/            # Controladores REST
│   │   │       │   ├── ActividadController.java
│   │   │       │   ├── EstudianteController.java
│   │   │       │   ├── HorarioController.java
│   │   │       │   ├── MateriaController.java
│   │   │       │   └── TutoriaController.java
│   │   │       ├── dto/                   # Data Transfer Objects
│   │   │       │   ├── ActividadDTO.java
│   │   │       │   ├── CrearActividadDTO.java
│   │   │       │   ├── CrearRecursoDTO.java
│   │   │       │   ├── CrearTutoriaDTO.java
│   │   │       │   ├── EstudianteDTO.java
│   │   │       │   ├── HorarioCompletoDTO.java
│   │   │       │   ├── HorarioDisponibleDTO.java
│   │   │       │   ├── MateriaDTO.java
│   │   │       │   ├── RecursoDTO.java
│   │   │       │   └── TutoriaDTO.java
│   │   │       ├── exception/              # Excepciones personalizadas
│   │   │       │   └── NotFoundException.java
│   │   │       ├── mapper/                 # Mappers
│   │   │       │   └── Mapper.java
│   │   │       ├── model/                  # Entidades JPA
│   │   │       │   ├── Actividad.java
│   │   │       │   ├── Curso.java
│   │   │       │   ├── CursoMateria.java
│   │   │       │   ├── Estudiante.java
│   │   │       │   ├── Horario.java
│   │   │       │   ├── Materia.java
│   │   │       │   ├── Recurso.java
│   │   │       │   ├── Tutor.java
│   │   │       │   └── Tutoria.java
│   │   │       ├── repository/            # Repositorios JPA
│   │   │       │   ├── ActividadRepository.java
│   │   │       │   ├── CursoRepository.java
│   │   │       │   ├── EstudianteRepository.java
│   │   │       │   ├── HorarioRepository.java
│   │   │       │   ├── MateriaRepository.java
│   │   │       │   ├── RecursoRepository.java
│   │   │       │   ├── TutorRepository.java
│   │   │       │   └── TutoriaRepository.java
│   │   │       ├── service/               # Servicios de negocio
│   │   │       │   ├── ActividadService.java
│   │   │       │   ├── EstudianteService.java
│   │   │       │   ├── HorarioService.java
│   │   │       │   ├── MateriaService.java
│   │   │       │   └── TutoriaService.java
│   │   │       └── ChatbottelegramApplication.java
│   │   └── resources/
│   │       ├── application.properties     # Configuración
│   │       ├── data.sql                   # Datos iniciales (opcional)
│   │       └── insert_test_data.sql      # Script de datos de prueba
│   └── test/                              # Tests unitarios
├── pom.xml                                # Configuración Maven
└── README.md
```

---

## Modelo de Datos

### Diagrama de Entidad-Relación

```
┌──────────┐         ┌──────────────┐         ┌──────────┐
│  Curso   │◄───────┤ CursoMateria ├───────►│ Materia  │
└──────────┘         └──────────────┘         └──────────┘
     │                                              │
     │                                              │
     │                                              │
     ▼                                              ▼
┌──────────┐                                  ┌──────────┐
│Estudiante│                                  │  Tutor   │
└──────────┘                                  └──────────┘
     │                                              │
     │                                              │
     │                                              │
     └──────────────┬──────────────────────────────┘
                    │
                    ▼
              ┌──────────┐
              │ Tutoria  │
              └──────────┘
                    │
                    ▼
              ┌──────────┐
              │ Horario  │
              └──────────┘

              ┌──────────┐
              │ Materia  │
              └──────────┘
                    │
                    ▼
              ┌──────────┐
              │Actividad │
              └──────────┘
                    │
                    ▼
              ┌──────────┐
              │ Recurso  │
              └──────────┘
```

### Entidades y Relaciones

#### 1. Curso
- **Descripción**: Representa un curso académico (año de estudio)
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `nombre` (String, NotNull)
- **Relaciones**:
  - `OneToMany` con `Estudiante`
  - `OneToMany` con `CursoMateria`

#### 2. Materia
- **Descripción**: Representa una materia académica
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `nombre` (String, NotNull)
- **Relaciones**:
  - `OneToMany` con `CursoMateria`
  - `OneToMany` con `Tutor`
  - `OneToMany` con `Actividad` (Cascade: ALL, OrphanRemoval: true)

#### 3. CursoMateria
- **Descripción**: Tabla intermedia que relaciona cursos con materias
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `cursoId` (FK → Curso)
  - `materiaId` (FK → Materia)
- **Relaciones**:
  - `ManyToOne` con `Curso`
  - `ManyToOne` con `Materia`

#### 4. Estudiante
- **Descripción**: Representa un estudiante del sistema
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `cedula` (String, NotNull, Unique, MaxLength: 10)
  - `nombre` (String, NotNull)
  - `cursoId` (FK → Curso)
- **Relaciones**:
  - `ManyToOne` con `Curso`
  - `OneToMany` con `Tutoria` (Cascade: ALL, OrphanRemoval: true)

#### 5. Tutor
- **Descripción**: Representa un tutor que imparte una materia
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `nombre` (String, NotNull)
  - `materiaId` (FK → Materia)
- **Relaciones**:
  - `ManyToOne` con `Materia`
  - `OneToMany` con `Horario` (Cascade: ALL, OrphanRemoval: true)
  - `OneToMany` con `Tutoria`

#### 6. Horario
- **Descripción**: Representa un horario disponible de un tutor
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `diaSemana` (String)
  - `horaInicio` (String)
  - `horaFin` (String)
  - `disponible` (Boolean, NotNull, Default: true)
  - `tutorId` (FK → Tutor)
- **Relaciones**:
  - `ManyToOne` con `Tutor`

#### 7. Tutoria
- **Descripción**: Representa una tutoría asignada entre un estudiante y un tutor
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `estudianteId` (FK → Estudiante)
  - `tutorId` (FK → Tutor)
  - `materiaId` (FK → Materia)
  - `horarioId` (FK → Horario)
  - `fechaCreacion` (LocalDate, NotNull, Default: CURRENT_DATE)
- **Relaciones**:
  - `ManyToOne` con `Estudiante`
  - `ManyToOne` con `Tutor`
  - `ManyToOne` con `Materia`
  - `ManyToOne` con `Horario`

#### 8. Actividad
- **Descripción**: Representa una actividad académica asociada a una materia
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `nombre` (String, NotNull)
  - `descripcion` (String, MaxLength: 1000)
  - `materiaId` (FK → Materia)
- **Relaciones**:
  - `ManyToOne` con `Materia`
  - `OneToMany` con `Recurso` (Cascade: ALL, OrphanRemoval: true)

#### 9. Recurso
- **Descripción**: Representa un recurso asociado a una actividad (por ejemplo, enlaces a Google Drive)
- **Atributos**:
  - `id` (Long, PK, Auto-incremental)
  - `urlGoogleDrive` (String, NotNull, MaxLength: 500)
  - `nombre` (String, MaxLength: 200)
  - `actividadId` (FK → Actividad)
- **Relaciones**:
  - `ManyToOne` con `Actividad`

### Reglas de Negocio

1. **Creación de Tutoría**:
   - El estudiante debe existir
   - El horario debe estar disponible
   - El tutor debe impartir la materia solicitada
   - Al crear una tutoría, el horario se marca como no disponible

2. **Validaciones**:
   - La cédula del estudiante debe ser única
   - La cédula debe tener máximo 10 caracteres
   - No se puede crear una tutoría en un horario ya ocupado

3. **Gestión de Actividades**:
   - Cada actividad debe estar asociada a una materia existente
   - Al eliminar una actividad, se eliminan automáticamente sus recursos asociados
   - Los recursos deben contener una URL válida de Google Drive

---

## API REST

### Base URL
```
http://localhost:8080/api
```

### Endpoints Disponibles

#### 1. Estudiantes

##### GET /api/estudiantes/{cedula}
Obtiene la información de un estudiante por su cédula.

**Parámetros:**
- `cedula` (Path Variable, String, Requerido): Cédula del estudiante

**Respuesta Exitosa (200 OK):**
```json
{
  "id": 1,
  "cedula": "1234567890",
  "nombre": "Juan Pérez",
  "cursoid": 1
}
```

**Respuesta de Error (404 Not Found):**
```json
{
  "message": "Estudiante no encontrado"
}
```

---

#### 2. Materias

##### GET /api/materias/{cedula}
Obtiene la lista de materias de un estudiante según su cédula.

**Parámetros:**
- `cedula` (Path Variable, String, Requerido): Cédula del estudiante

**Respuesta Exitosa (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Matemáticas I"
  },
  {
    "id": 3,
    "nombre": "Programación I"
  }
]
```

---

#### 3. Horarios

##### GET /api/horarios/tutor/{materiaId}
Obtiene los horarios disponibles filtrados por materia.

**Parámetros:**
- `materiaId` (Path Variable, Long, Requerido): ID de la materia

**Respuesta Exitosa (200 OK):**
```json
[
  {
    "horarioId": 1,
    "tutorId": 1,
    "tutorNombre": "Prof. Roberto Silva",
    "dia": "Lunes",
    "horaInicio": "09:00",
    "horaFin": "10:30"
  }
]
```

##### GET /api/horarios/materia/{materiaId}
Obtiene información completa de horarios (incluyendo tutor y materia) filtrados por materia.

**Parámetros:**
- `materiaId` (Path Variable, Long, Requerido): ID de la materia

**Respuesta Exitosa (200 OK):**
```json
[
  {
    "horarioId": 1,
    "tutorId": 1,
    "materiaId": 1,
    "diaSemana": "Lunes",
    "horaInicio": "09:00",
    "horaFin": "10:30",
    "tutorNombre": "Prof. Roberto Silva",
    "materiaNombre": "Matemáticas I"
  }
]
```

---

#### 4. Tutorías

##### POST /api/tutorias
Crea una nueva tutoría.

**Body (JSON):**
```json
{
  "cedula": "1234567890",
  "materiaId": 1,
  "horarioId": 1
}
```

**Validaciones:**
- `cedula`: Requerido, mínimo 5 caracteres
- `materiaId`: Requerido, número positivo
- `horarioId`: Requerido, número positivo

**Respuesta Exitosa (201 Created):**
```json
{
  "id": 1,
  "estudiante": {
    "id": 1,
    "cedula": "1234567890",
    "nombre": "Juan Pérez"
  },
  "tutor": {
    "id": 1,
    "nombre": "Prof. Roberto Silva"
  },
  "materia": {
    "id": 1,
    "nombre": "Matemáticas I"
  },
  "horario": {
    "id": 1,
    "diaSemana": "Lunes",
    "horaInicio": "09:00",
    "horaFin": "10:30"
  },
  "fechaCreacion": "2024-01-15"
}
```

**Respuestas de Error:**
- **400 Bad Request**: Validación fallida
- **404 Not Found**: Estudiante, horario o materia no encontrados
- **409 Conflict**: Horario no disponible o tutor no imparte la materia

---

#### 5. Actividades

##### GET /api/actividades/materia/{materiaId}
Obtiene todas las actividades asociadas a una materia específica.

**Parámetros:**
- `materiaId` (Path Variable, Long, Requerido): ID de la materia

**Respuesta Exitosa (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Tarea de Álgebra",
    "descripcion": "Resolver ejercicios de ecuaciones lineales",
    "materia": {
      "id": 1,
      "nombre": "Matemáticas I"
    },
    "recursos": [
      {
        "id": 1,
        "nombre": "Guía de ejercicios",
        "urlGoogleDrive": "https://drive.google.com/file/d/..."
      },
      {
        "id": 2,
        "nombre": "Solucionario",
        "urlGoogleDrive": "https://drive.google.com/file/d/..."
      }
    ]
  }
]
```

##### GET /api/actividades/{id}
Obtiene una actividad específica por su ID.

**Parámetros:**
- `id` (Path Variable, Long, Requerido): ID de la actividad

**Respuesta Exitosa (200 OK):**
```json
{
  "id": 1,
  "nombre": "Tarea de Álgebra",
  "descripcion": "Resolver ejercicios de ecuaciones lineales",
  "materia": {
    "id": 1,
    "nombre": "Matemáticas I"
  },
  "recursos": [
    {
      "id": 1,
      "nombre": "Guía de ejercicios",
      "urlGoogleDrive": "https://drive.google.com/file/d/..."
    }
  ]
}
```

**Respuesta de Error (404 Not Found):**
```json
{
  "message": "Actividad no encontrada"
}
```

##### POST /api/actividades
Crea una nueva actividad con sus recursos asociados.

**Body (JSON):**
```json
{
  "nombre": "Tarea de Álgebra",
  "descripcion": "Resolver ejercicios de ecuaciones lineales",
  "materiaId": 1,
  "recursos": [
    {
      "nombre": "Guía de ejercicios",
      "urlGoogleDrive": "https://drive.google.com/file/d/..."
    },
    {
      "nombre": "Solucionario",
      "urlGoogleDrive": "https://drive.google.com/file/d/..."
    }
  ]
}
```

**Validaciones:**
- `nombre`: Requerido
- `materiaId`: Requerido, debe existir en la base de datos
- `recursos`: Opcional, array de recursos
  - `urlGoogleDrive`: Requerido si se envía un recurso
  - `nombre`: Opcional

**Respuesta Exitosa (201 Created):**
```json
{
  "id": 1,
  "nombre": "Tarea de Álgebra",
  "descripcion": "Resolver ejercicios de ecuaciones lineales",
  "materia": {
    "id": 1,
    "nombre": "Matemáticas I"
  },
  "recursos": [
    {
      "id": 1,
      "nombre": "Guía de ejercicios",
      "urlGoogleDrive": "https://drive.google.com/file/d/..."
    },
    {
      "id": 2,
      "nombre": "Solucionario",
      "urlGoogleDrive": "https://drive.google.com/file/d/..."
    }
  ]
}
```

**Respuestas de Error:**
- **400 Bad Request**: Validación fallida
- **404 Not Found**: Materia no encontrada

##### DELETE /api/actividades/{id}
Elimina una actividad y todos sus recursos asociados.

**Parámetros:**
- `id` (Path Variable, Long, Requerido): ID de la actividad

**Respuesta Exitosa (204 No Content):**
Sin contenido en el cuerpo de la respuesta.

**Respuesta de Error (404 Not Found):**
```json
{
  "message": "Actividad no encontrada"
}
```

---

### Documentación Swagger

La documentación interactiva de la API está disponible en:
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **API Docs (JSON)**: `http://localhost:8080/api-docs`
- **API Docs (YAML)**: `http://localhost:8080/api-docs.yaml`

---

## Bot de Telegram

### Configuración

El bot se configura mediante las siguientes propiedades en `application.properties`:

```properties
telegram.bot.token=TU_TOKEN_AQUI
telegram.bot.username=TU_BOT_USERNAME_AQUI
```

### Comandos Disponibles

#### /start
Inicia el bot y muestra un mensaje de bienvenida.

**Ejemplo:**
```
Usuario: /start
Bot: 👋 ¡Hola [nombre]! Bienvenido al Bot de Tutorías.
     📚 Este bot te ayuda a gestionar tus tutorías.
     Usa /help para ver los comandos disponibles.
```

---

#### /help o /ayuda
Muestra la lista de comandos disponibles.

**Ejemplo:**
```
Usuario: /help
Bot: 📖 Comandos disponibles:
     /start - Iniciar el bot
     /help - Mostrar esta ayuda
     /estudiante [cédula] - Obtener información de un estudiante
     /materias [cédula] - Listar materias de un estudiante
     /horario [nombre materia] - Listar horarios disponibles por materia
     /horariosmateria [nombre materia] - Listar horarios completos por materia
     /creartutoria [cédula] [nombre materia] [horarioId] - Crear una tutoría
     /actividades [nombre materia] - Listar actividades de una materia
     /actividad [actividadId] - Ver actividad específica con recursos
     /menuactividades [nombre materia] - Menú completo de actividades y recursos
```

---

#### /estudiante [cédula]
Obtiene la información de un estudiante.

**Parámetros:**
- `cédula` (String, Requerido): Cédula del estudiante

**Ejemplo:**
```
Usuario: /estudiante 1234567890
Bot: 👤 Información del Estudiante
     🆔 ID: 1
     🆔 Cédula: 1234567890
     👤 Nombre: Juan Pérez
     📚 Curso ID: 1
```

---

#### /materias [cédula]
Lista las materias de un estudiante.

**Parámetros:**
- `cédula` (String, Requerido): Cédula del estudiante

**Ejemplo:**
```
Usuario: /materias 1234567890
Bot: 📚 Materias del Estudiante:
     • Matemáticas I (ID: 1)
     • Programación I (ID: 3)
```

---

#### /horario [nombre materia]
Lista los horarios disponibles filtrados por materia.

**Parámetros:**
- `nombre materia` (String, Requerido): Nombre de la materia (puede ser parcial)

**Ejemplo:**
```
Usuario: /horario Matemáticas
Bot: 📅 Horarios Disponibles:
     🆔 ID: 1
     👨‍🏫 Tutor: Prof. Roberto Silva
     📆 Día: Lunes
     🕐 Hora: 09:00 - 10:30
```

**Nota:** La búsqueda es insensible a mayúsculas/minúsculas y permite coincidencias parciales.

---

#### /horariosmateria [nombre materia] o /horarios [nombre materia]
Lista información completa de horarios por materia (incluyendo tutor y materia).

**Parámetros:**
- `nombre materia` (String, Requerido): Nombre de la materia (puede ser parcial)

**Ejemplo:**
```
Usuario: /horariosmateria Programación
Bot: 📅 Horarios Completos por Materia:
     📚 Materia: Programación I
     ━━━━━━━━━━━━━━━━━━━━
     🆔 ID Horario: 7
     👨‍🏫 Tutor: Prof. Diego Ramírez
     📆 Día: Lunes
     🕐 Hora: 11:00 - 12:30
```

---

#### /creartutoria
Inicia un flujo interactivo para crear una nueva tutoría usando botones.

**Flujo del proceso:**

1. **Paso 1 - Ingresar cédula:**
   ```
   Usuario: /creartutoria
   Bot: 📝 Crear Nueva Tutoría
        👤 Por favor, ingresa tu cédula:
        💡 Ejemplo: 1234567890
        ❌ Escribe /cancelar para cancelar el proceso.
   ```

2. **Paso 2 - Seleccionar materia (botones):**
   ```
   Usuario: 1234567890
   Bot: 👤 Estudiante: Juan Pérez
        📚 Selecciona una materia:
        [📚 Matemáticas I]  ← Botón
        [📚 Programación I]  ← Botón
        [📚 Base de Datos]  ← Botón
   ```

3. **Paso 3 - Seleccionar horario (botones):**
   ```
   Usuario: [Clic en "📚 Matemáticas I"]
   Bot: 📚 Materia seleccionada: Matemáticas I
        📅 Selecciona un horario disponible:
        [📅 Lunes 09:00-10:30 (Prof. Roberto Silva)]  ← Botón
        [📅 Miércoles 14:00-15:30 (Prof. Roberto Silva)]  ← Botón
        [❌ Cancelar]  ← Botón
   ```

4. **Paso 4 - Confirmar creación:**
   ```
   Usuario: [Clic en un horario]
   Bot: ✅ Resumen de la Tutoría
        👤 Estudiante: 1234567890
        📚 Materia: Matemáticas I
        👨‍🏫 Tutor: Prof. Roberto Silva
        📆 Día: Lunes
        🕐 Hora: 09:00 - 10:30
        ¿Confirmas la creación de esta tutoría?
        [✅ Confirmar]  [❌ Cancelar]  ← Botones
   ```

5. **Paso 5 - Confirmación final:**
   ```
   Usuario: [Clic en "✅ Confirmar"]
   Bot: ✅ ¡Tutoría creada exitosamente!
        🆔 ID Tutoría: 1
        👤 Estudiante: Juan Pérez
        👨‍🏫 Tutor: Prof. Roberto Silva
        📚 Materia: Matemáticas I
        📅 Fecha Creación: 2024-01-15
   ```

**Comandos adicionales:**
- `/cancelar` o `/cancel` - Cancela el proceso de creación de tutoría en cualquier momento

**Errores Posibles:**
- ❌ Estudiante no encontrado
- ❌ No se encontraron materias para este estudiante
- ❌ No hay horarios disponibles para la materia seleccionada
- ❌ Horario no disponible (si fue ocupado mientras seleccionabas)
- ❌ El tutor no imparte la materia solicitada

---

#### /actividades [nombre materia]
Lista todas las actividades asociadas a una materia específica.

**Parámetros:**
- `nombre materia` (String, Requerido): Nombre de la materia (puede ser parcial)

**Ejemplo:**
```
Usuario: /actividades Matemáticas
Bot: 📝 Actividades de la Materia:

     📚 Materia: Matemáticas I

     ━━━━━━━━━━━━━━━━━━━━
     🆔 ID: 1
     📝 Nombre: Tarea de Álgebra
     📄 Descripción: Resolver ejercicios de ecuaciones lineales
     📎 Recursos: 2

     ━━━━━━━━━━━━━━━━━━━━
     🆔 ID: 2
     📝 Nombre: Examen Parcial
     📄 Descripción: Evaluación del primer parcial
     📎 Recursos: 1

     💡 Usa /actividad [id] para ver los recursos de una actividad específica.
     💡 Ejemplo: /actividad 1
```

**Nota:** La búsqueda es insensible a mayúsculas/minúsculas y permite coincidencias parciales.

**Errores Posibles:**
- ❌ Materia no encontrada
- ❌ No se encontraron actividades para esta materia

---

#### /actividad [actividadId]
Muestra los detalles completos de una actividad específica, incluyendo todos sus recursos con enlaces a Google Drive.

**Parámetros:**
- `actividadId` (Long, Requerido): ID de la actividad

**Ejemplo:**
```
Usuario: /actividad 1
Bot: 📝 Detalles de la Actividad

     🆔 ID: 1
     📝 Nombre: Tarea de Álgebra
     📄 Descripción: Resolver ejercicios de ecuaciones lineales
     📚 Materia: Matemáticas I

     📎 Recursos Disponibles:

     ━━━━━━━━━━━━━━━━━━━━
     📌 Recurso 1
     📄 Nombre: Guía de ejercicios
     🔗 Enlace Google Drive:
     https://drive.google.com/file/d/1a2b3c4d5e6f7g8h9i0j

     ━━━━━━━━━━━━━━━━━━━━
     📌 Recurso 2
     📄 Nombre: Solucionario
     🔗 Enlace Google Drive:
     https://drive.google.com/file/d/9z8y7x6w5v4u3t2s1r0q
```

**Errores Posibles:**
- ❌ Actividad no encontrada
- ❌ El ID debe ser un número

---

#### /menuactividades [nombre materia]
Muestra un menú completo y formateado con todas las actividades de una materia y todos sus recursos asociados.

**Parámetros:**
- `nombre materia` (String, Requerido): Nombre de la materia (puede ser parcial)

**Ejemplo:**
```
Usuario: /menuactividades Matemáticas
Bot: 📚 MATERIA: MATEMÁTICAS I
     ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

     📝 ACTIVIDAD 1
     🆔 ID: 1
     📌 Nombre: Tarea de Álgebra
     📄 Descripción: Resolver ejercicios de ecuaciones lineales

        📎 RECURSOS (2):
        ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        📌 Guía de ejercicios
        🔗 https://drive.google.com/file/d/1a2b3c4d5e6f7g8h9i0j
        ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        📌 Solucionario
        🔗 https://drive.google.com/file/d/9z8y7x6w5v4u3t2s1r0q

     ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

     📝 ACTIVIDAD 2
     🆔 ID: 2
     📌 Nombre: Examen Parcial
     📄 Descripción: Evaluación del primer parcial

        📎 RECURSOS (1):
        ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
        📌 Examen resuelto
        🔗 https://drive.google.com/file/d/5k4j3h2g1f0e9d8c7b6a
```

**Nota:** La búsqueda es insensible a mayúsculas/minúsculas y permite coincidencias parciales.

**Errores Posibles:**
- ❌ Materia no encontrada
- ❌ No se encontraron actividades para esta materia

---

## Configuración

### application.properties

```properties
# Configuración de la aplicación
spring.application.name=chatbottelegram

# Configuración de base de datos
spring.datasource.url=jdbc:postgresql://localhost:5432/tutoriasdb
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD
spring.datasource.driver-class-name=org.postgresql.Driver

# Configuración de JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.show-sql=true

# Configuración de SpringDoc OpenAPI (Swagger)
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
springdoc.swagger-ui.tagsSorter=alpha

# Configuración de Telegram Bot
telegram.bot.token=TU_TOKEN_AQUI
telegram.bot.username=TU_BOT_USERNAME_AQUI
```

### Variables de Entorno Recomendadas

Para producción, se recomienda usar variables de entorno:

```properties
spring.datasource.password=${DB_PASSWORD}
telegram.bot.token=${TELEGRAM_BOT_TOKEN}
telegram.bot.username=${TELEGRAM_BOT_USERNAME}
```

---

## Instalación y Despliegue

### Requisitos Previos

- **Java 21** o superior
- **Maven 3.6+**
- **PostgreSQL 12+**
- **Token de Bot de Telegram** (obtener de @BotFather)

### Pasos de Instalación

#### 1. Clonar el Repositorio
```bash
git clone [URL_DEL_REPOSITORIO]
cd chatbottelegram
```

#### 2. Configurar Base de Datos

Crear la base de datos en PostgreSQL:
```sql
CREATE DATABASE tutoriasdb;
```

#### 3. Configurar application.properties

Editar `src/main/resources/application.properties` con tus credenciales:
- URL de base de datos
- Usuario y contraseña de PostgreSQL
- Token y username del bot de Telegram

#### 4. Compilar el Proyecto
```bash
mvn clean install
```

#### 5. Ejecutar la Aplicación
```bash
mvn spring-boot:run
```

O ejecutar el JAR:
```bash
java -jar target/chatbottelegram-0.0.1-SNAPSHOT.jar
```

#### 6. Insertar Datos de Prueba (Opcional)

Ejecutar el script SQL:
```bash
psql -U postgres -d tutoriasdb -f src/main/resources/insert_test_data.sql
```

### Verificación

1. **API REST**: `http://localhost:8080/swagger-ui.html`
2. **Bot de Telegram**: Buscar el bot por su username y enviar `/start`

---

## Uso del Sistema

### Flujo de Trabajo Típico

1. **Consulta de Estudiante**
   - Usuario consulta información del estudiante por cédula
   - Sistema devuelve datos del estudiante y su curso

2. **Consulta de Materias**
   - Usuario consulta materias de un estudiante
   - Sistema devuelve lista de materias según el curso del estudiante

3. **Consulta de Horarios**
   - Usuario consulta horarios disponibles de una materia
   - Sistema devuelve horarios con información del tutor

4. **Creación de Tutoría**
   - Usuario crea una tutoría con cédula, materia y horario
   - Sistema valida:
     - Existencia del estudiante
     - Disponibilidad del horario
     - Que el tutor imparta la materia
   - Sistema marca el horario como no disponible
   - Sistema crea la tutoría

### Ejemplos de Uso

#### Desde API REST

```bash
# Obtener estudiante
curl http://localhost:8080/api/estudiantes/1234567890

# Obtener materias
curl http://localhost:8080/api/materias/1234567890

# Obtener horarios
curl http://localhost:8080/api/horarios/materia/1

# Crear tutoría
curl -X POST http://localhost:8080/api/tutorias \
  -H "Content-Type: application/json" \
  -d '{
    "cedula": "1234567890",
    "materiaId": 1,
    "horarioId": 1
  }'

# Obtener actividades por materia
curl http://localhost:8080/api/actividades/materia/1

# Crear actividad con recursos
curl -X POST http://localhost:8080/api/actividades \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Tarea de Álgebra",
    "descripcion": "Resolver ejercicios de ecuaciones",
    "materiaId": 1,
    "recursos": [
      {
        "nombre": "Guía de ejercicios",
        "urlGoogleDrive": "https://drive.google.com/file/d/..."
      }
    ]
  }'
```

#### Desde Bot de Telegram

1. Buscar el bot en Telegram
2. Enviar `/start` para iniciar
3. Usar los comandos disponibles según necesidad

---

## Consideraciones de Seguridad

### Recomendaciones

1. **Credenciales**: No commitear credenciales en el repositorio
2. **Variables de Entorno**: Usar variables de entorno para datos sensibles
3. **Validación**: Todas las entradas deben ser validadas
4. **Autenticación**: Considerar agregar autenticación JWT para producción
5. **HTTPS**: Usar HTTPS en producción

---

## Mantenimiento y Soporte

### Logs

Los logs de la aplicación se pueden configurar en `application.properties`:
```properties
logging.level.com.amaru.chatbottelegram=DEBUG
logging.level.org.springframework.web=INFO
```

### Monitoreo

- Revisar logs de la aplicación
- Monitorear uso de la base de datos
- Verificar estado del bot de Telegram

---

## Mejoras Futuras

- [x] Sistema de actividades y recursos por materia
- [ ] Autenticación y autorización (JWT)
- [ ] Notificaciones automáticas
- [ ] Dashboard administrativo
- [ ] Reportes y estadísticas
- [ ] Integración con sistemas de calendario
- [ ] Soporte para múltiples idiomas
- [ ] Historial de tutorías
- [ ] Sistema de calificaciones
- [ ] Validación de URLs de Google Drive
- [ ] Sistema de categorías para recursos

---

## Contacto y Soporte

Para más información o soporte, contactar al equipo de desarrollo.

---

**Última actualización**: 2024  
**Versión del documento**: 1.0.0

