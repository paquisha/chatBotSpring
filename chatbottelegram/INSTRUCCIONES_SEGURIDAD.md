# 🔒 Instrucciones de Seguridad Implementadas

## ✅ Implementación Completada

Se ha implementado un sistema completo de seguridad con Spring Security + JWT. A continuación, los pasos para usar el sistema:

---

## 🚀 Pasos para Usar el Sistema

### 1. Configurar Variables de Entorno

**Opción A: Usar archivo `.env` (Recomendado para desarrollo)**

Crear archivo `.env` en la raíz del proyecto:
```env
DB_URL=jdbc:postgresql://localhost:5432/tutoriasdb
DB_USERNAME=postgres
DB_PASSWORD=tu_password_seguro
TELEGRAM_BOT_TOKEN=tu_token_aqui
TELEGRAM_BOT_USERNAME=tu_bot_username
JWT_SECRET=tu_secret_key_muy_larga_y_segura_minimo_256_bits
JWT_EXPIRATION=86400000
SWAGGER_ENABLED=true
```

**Opción B: Usar `application-local.properties`**

Copiar `application-local.properties.example` a `application-local.properties` y completar los valores.

**Opción C: Variables de entorno del sistema**

Configurar las variables directamente en tu sistema operativo.

---

### 2. Compilar el Proyecto

```bash
mvn clean install
```

Esto descargará las nuevas dependencias de seguridad (Spring Security y JWT).

---

### 3. Crear Usuario Administrador (Primera vez)

Ejecutar la aplicación y registrar un usuario administrador:

**POST** `/api/auth/register`
```json
{
  "username": "admin",
  "password": "admin123",
  "role": "ADMIN"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "admin",
  "role": "ADMIN"
}
```

---

### 4. Usar el Token JWT

Para acceder a los endpoints protegidos, incluir el token en el header:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## 📋 Endpoints de Autenticación

### POST `/api/auth/login`
Autentica un usuario y devuelve un token JWT.

**Request:**
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "admin",
  "role": "ADMIN"
}
```

**Response (401 Unauthorized):**
Credenciales inválidas

---

### POST `/api/auth/register`
Registra un nuevo usuario en el sistema.

**Request:**
```json
{
  "username": "estudiante1",
  "password": "password123",
  "role": "ESTUDIANTE"
}
```

**Roles válidos:** `ESTUDIANTE`, `TUTOR`, `ADMIN`

**Response (201 Created):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "estudiante1",
  "role": "ESTUDIANTE"
}
```

**Response (400 Bad Request):**
- Username ya existe
- Datos inválidos

---

## 🔐 Permisos por Rol

### ESTUDIANTE
- ✅ Ver sus materias (`/api/materias/{cedula}`)
- ✅ Ver horarios disponibles (`/api/horarios/**`)
- ✅ Ver actividades (`/api/actividades/**`)
- ✅ Crear tutorías (`/api/tutorias`)

### TUTOR
- ✅ Ver materias y horarios
- ✅ Crear/modificar/eliminar actividades (`/api/actividades`)

### ADMIN
- ✅ Acceso completo a todos los endpoints
- ✅ Acceso a Swagger (si está protegido)

---

## 🛡️ Endpoints Protegidos

### Sin Autenticación (Públicos)
- `/api/auth/**` - Endpoints de autenticación
- `/swagger-ui/**` - Swagger UI (en desarrollo)

### Requieren Autenticación
- `/api/actividades` - Crear actividades (TUTOR, ADMIN)
- `/api/actividades/**` - Gestionar actividades (TUTOR, ADMIN)
- `/api/tutorias` - Crear tutorías (ESTUDIANTE, ADMIN)
- `/api/materias/**` - Ver materias (ESTUDIANTE, TUTOR, ADMIN)
- `/api/horarios/**` - Ver horarios (ESTUDIANTE, TUTOR, ADMIN)

---

## 📝 Ejemplo de Uso con cURL

### 1. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### 2. Usar Token para Acceder a Endpoint Protegido
```bash
curl -X GET http://localhost:8080/api/actividades/materia/1 \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

---

## 🔧 Configuración Avanzada

### Cambiar Expiración del Token

En `application.properties`:
```properties
jwt.expiration=3600000  # 1 hora en milisegundos
```

### Cambiar Secret Key

**IMPORTANTE:** Usa una clave segura en producción (mínimo 256 bits).

En `application.properties` o variable de entorno:
```properties
jwt.secret=tu_clave_super_segura_y_larga_minimo_256_bits
```

### Proteger Swagger en Producción

En `application.properties`:
```properties
SWAGGER_ENABLED=false
```

O modificar `SecurityConfig.java` para requerir autenticación:
```java
.requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/api-docs/**")
    .hasRole("ADMIN")
```

---

## ⚠️ IMPORTANTE

1. **NUNCA** commitees credenciales al repositorio
2. **SIEMPRE** usa variables de entorno en producción
3. **CAMBIA** el JWT_SECRET por defecto antes de producción
4. **PROTEGE** Swagger en producción
5. **USA** HTTPS en producción

---

## 🐛 Solución de Problemas

### Error: "Usuario no encontrado"
- Verifica que el usuario existe en la base de datos
- Verifica que el username es correcto

### Error: "Credenciales inválidas"
- Verifica que la contraseña es correcta
- Verifica que el usuario está habilitado (`enabled = true`)

### Error: "Access Denied"
- Verifica que el token JWT es válido
- Verifica que el usuario tiene el rol necesario
- Verifica que el token no ha expirado

### Error: "JWT signature does not match"
- Verifica que el `JWT_SECRET` es el mismo que se usó para generar el token
- Regenera el token con el secret correcto

---

## 📚 Archivos Creados/Modificados

### Nuevos Archivos:
- `model/Usuario.java` - Entidad de usuario
- `repository/UsuarioRepository.java` - Repositorio de usuarios
- `security/CustomUserDetailsService.java` - Servicio de autenticación
- `security/JwtTokenProvider.java` - Proveedor de tokens JWT
- `security/JwtAuthenticationFilter.java` - Filtro de autenticación
- `dto/LoginRequestDTO.java` - DTO para login
- `dto/RegisterRequestDTO.java` - DTO para registro
- `dto/AuthResponseDTO.java` - DTO para respuesta de autenticación
- `exception/BadRequestException.java` - Excepción para errores 400
- `application-local.properties.example` - Ejemplo de configuración local

### Archivos Modificados:
- `pom.xml` - Agregadas dependencias de seguridad
- `application.properties` - Configurado para usar variables de entorno
- `config/SecurityConfig.java` - Configuración de seguridad activada
- `controller/AuthController.java` - Implementación completa de autenticación
- `.gitignore` - Protección de archivos sensibles

---

## ✅ Checklist de Implementación

- [x] Variables de entorno configuradas
- [x] Dependencias agregadas al pom.xml
- [x] Entidad Usuario creada
- [x] UsuarioRepository creado
- [x] CustomUserDetailsService implementado
- [x] SecurityConfig activado con JWT
- [x] AuthController completo
- [x] DTOs creados
- [x] Excepciones creadas
- [x] Documentación creada

---

## 🎯 Próximos Pasos (Opcional)

1. **Rate Limiting** - Limitar requests por minuto
2. **Refresh Tokens** - Renovación automática de tokens
3. **Logging de Seguridad** - Registrar intentos de acceso
4. **Validación de URLs** - Validar URLs de Google Drive
5. **HTTPS** - Configurar certificado SSL

---

**¡La seguridad está implementada y lista para usar!** 🎉

