# Guía de Seguridad - Sistema de Gestión de Tutorías

## 🔒 Problemas de Seguridad Identificados

### Críticos ⚠️
1. **Credenciales hardcodeadas** en `application.properties`
2. **Sin autenticación/autorización** en endpoints REST
3. **Swagger expuesto públicamente** sin restricciones
4. **Sin validación de entrada** en algunos endpoints
5. **Token de Telegram expuesto** en código fuente

### Importantes ⚡
6. Sin protección CSRF
7. Sin rate limiting
8. Sin logging de seguridad
9. Sin encriptación de datos sensibles
10. Sin validación de URLs de Google Drive

---

## 🛡️ Recomendaciones de Seguridad

### 1. Autenticación y Autorización con JWT (Recomendado)

**¿Por qué?**
- Protege los endpoints REST de acceso no autorizado
- Permite control de acceso basado en roles (estudiante, tutor, administrador)
- Estándar de la industria para APIs REST

**Implementación:**
- Spring Security + JWT
- Tokens con expiración
- Refresh tokens para renovación

### 2. Variables de Entorno para Credenciales

**¿Por qué?**
- Evita exponer credenciales en el código fuente
- Facilita el despliegue en diferentes entornos
- Mejores prácticas de seguridad

**Implementación:**
- Usar `application.properties` con variables de entorno
- Crear `.env` para desarrollo local
- Usar secretos en producción (AWS Secrets Manager, Azure Key Vault, etc.)

### 3. Protección de Swagger

**¿Por qué?**
- Swagger expone toda la estructura de la API
- Puede ser usado por atacantes para entender el sistema
- Debe estar protegido o deshabilitado en producción

**Implementación:**
- Autenticación básica para Swagger
- Deshabilitar en producción
- Restringir por IP

### 4. Validación y Sanitización de Entrada

**¿Por qué?**
- Previene inyección SQL, XSS, y otros ataques
- Asegura integridad de datos
- Mejora la experiencia del usuario

**Implementación:**
- Validaciones con Bean Validation
- Sanitización de URLs
- Validación de formato de cédula

### 5. Rate Limiting

**¿Por qué?**
- Previene ataques de fuerza bruta
- Protege contra DDoS
- Controla el uso de recursos

**Implementación:**
- Spring Boot Starter Resilience4j
- Bucket4j para rate limiting
- Configuración por endpoint

### 6. HTTPS Obligatorio

**¿Por qué?**
- Encripta la comunicación entre cliente y servidor
- Previene interceptación de datos
- Requisito para producción

**Implementación:**
- Certificado SSL/TLS
- Configuración en Spring Boot
- Redirección HTTP a HTTPS

### 7. Logging de Seguridad

**¿Por qué?**
- Detecta intentos de acceso no autorizado
- Facilita auditoría y forensia
- Cumplimiento normativo

**Implementación:**
- Logs de autenticación
- Logs de operaciones críticas
- Alertas automáticas

### 8. Protección CSRF

**¿Por qué?**
- Previene ataques Cross-Site Request Forgery
- Protege operaciones de escritura
- Importante para aplicaciones web

**Implementación:**
- Spring Security CSRF protection
- Tokens CSRF para formularios

---

## 📋 Plan de Implementación por Prioridad

### Fase 1: Crítico (Implementar Inmediatamente)
1. ✅ Mover credenciales a variables de entorno
2. ✅ Implementar autenticación JWT básica
3. ✅ Proteger Swagger con autenticación
4. ✅ Validar y sanitizar todas las entradas

### Fase 2: Importante (Implementar Próximamente)
5. ✅ Rate limiting en endpoints públicos
6. ✅ HTTPS obligatorio
7. ✅ Logging de seguridad
8. ✅ Protección CSRF

### Fase 3: Mejoras (Implementar a Mediano Plazo)
9. ✅ Encriptación de datos sensibles
10. ✅ Validación de URLs de Google Drive
11. ✅ Auditoría completa de operaciones
12. ✅ Monitoreo y alertas

---

## 🔧 Pasos de Implementación Detallados

### Paso 1: Variables de Entorno

**Archivo: `.env` (crear en raíz del proyecto)**
```env
DB_URL=jdbc:postgresql://localhost:5432/tutoriasdb
DB_USERNAME=postgres
DB_PASSWORD=tu_password_seguro
TELEGRAM_BOT_TOKEN=tu_token_aqui
TELEGRAM_BOT_USERNAME=tu_bot_username
JWT_SECRET=tu_secret_key_muy_larga_y_segura_minimo_256_bits
JWT_EXPIRATION=86400000
```

**Archivo: `.gitignore` (agregar)**
```
.env
application-local.properties
*.log
```

**Archivo: `application.properties` (modificar)**
```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
telegram.bot.token=${TELEGRAM_BOT_TOKEN}
telegram.bot.username=${TELEGRAM_BOT_USERNAME}
```

### Paso 2: Spring Security + JWT

**Dependencias a agregar en `pom.xml`:**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.3</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>
```

### Paso 3: Configuración de Seguridad

**Crear clases:**
- `SecurityConfig` - Configuración de Spring Security
- `JwtTokenProvider` - Generación y validación de tokens
- `JwtAuthenticationFilter` - Filtro para validar tokens
- `UserDetailsService` - Servicio de autenticación
- `AuthController` - Endpoints de login/registro

### Paso 4: Roles y Permisos

**Roles sugeridos:**
- `ROLE_ESTUDIANTE` - Puede ver sus materias, crear tutorías
- `ROLE_TUTOR` - Puede ver sus horarios, gestionar actividades
- `ROLE_ADMIN` - Acceso completo al sistema

### Paso 5: Protección de Endpoints

**Ejemplo:**
```java
@PreAuthorize("hasRole('ESTUDIANTE')")
@GetMapping("/api/materias/{cedula}")
public ResponseEntity<List<MateriaDTO>> getMaterias(@PathVariable String cedula) {
    // Solo estudiantes pueden ver sus materias
}
```

---

## 🚀 Implementación Recomendada: Spring Security + JWT

Esta es la solución más completa y estándar para APIs REST en Spring Boot.

### Ventajas:
- ✅ Estándar de la industria
- ✅ Escalable y mantenible
- ✅ Soporte completo de Spring
- ✅ Control granular de acceso
- ✅ Tokens stateless (mejor rendimiento)

### Desventajas:
- ⚠️ Requiere más configuración inicial
- ⚠️ Necesita gestión de usuarios/roles

---

## 🔐 Alternativa Más Simple: API Keys

Si necesitas una solución más rápida y simple:

### Ventajas:
- ✅ Implementación rápida
- ✅ Sin gestión de usuarios compleja
- ✅ Adecuado para APIs internas

### Desventajas:
- ⚠️ Menos seguro que JWT
- ⚠️ Difícil de revocar tokens
- ⚠️ No hay expiración automática

---

## 📝 Checklist de Seguridad

### Antes de Producción:
- [ ] Credenciales en variables de entorno
- [ ] Autenticación implementada
- [ ] Swagger protegido o deshabilitado
- [ ] HTTPS configurado
- [ ] Validación de entrada completa
- [ ] Rate limiting activo
- [ ] Logging de seguridad configurado
- [ ] Backup de base de datos automatizado
- [ ] Firewall configurado
- [ ] Monitoreo activo

---

## 🔍 Auditoría de Seguridad

### Revisar periódicamente:
1. Logs de acceso y autenticación
2. Intentos de acceso fallidos
3. Uso de recursos del sistema
4. Actualizaciones de dependencias
5. Configuración de seguridad

---

## 📚 Recursos Adicionales

- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [JWT Best Practices](https://datatracker.ietf.org/doc/html/rfc8725)

---

## ⚠️ IMPORTANTE

**NUNCA:**
- ❌ Commitees credenciales al repositorio
- ❌ Expongas Swagger en producción sin protección
- ❌ Uses contraseñas débiles
- ❌ Olvides actualizar dependencias
- ❌ Expongas tokens en logs

**SIEMPRE:**
- ✅ Usa variables de entorno
- ✅ Implementa HTTPS
- ✅ Valida todas las entradas
- ✅ Mantén logs de seguridad
- ✅ Actualiza dependencias regularmente

