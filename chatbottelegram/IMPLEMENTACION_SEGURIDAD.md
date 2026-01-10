# 🔒 Guía de Implementación de Seguridad - Paso a Paso

## 📋 Resumen de Recomendaciones

Para tu proyecto Spring Boot con API REST y Bot de Telegram, te recomiendo implementar:

### 🥇 Opción Recomendada: **Spring Security + JWT**
- ✅ Más seguro y estándar
- ✅ Escalable y mantenible
- ✅ Control granular de acceso
- ⚠️ Requiere más configuración inicial

### 🥈 Alternativa Simple: **API Keys + Validación Básica**
- ✅ Implementación rápida
- ✅ Adecuado para APIs internas
- ⚠️ Menos seguro que JWT

---

## 🚀 IMPLEMENTACIÓN PASO A PASO

### FASE 1: Protección Inmediata (Sin código adicional)

#### Paso 1.1: Mover Credenciales a Variables de Entorno

**1. Crear archivo `.env` en la raíz del proyecto:**
```env
DB_URL=jdbc:postgresql://localhost:5432/tutoriasdb
DB_USERNAME=postgres
DB_PASSWORD=tu_password_seguro
TELEGRAM_BOT_TOKEN=tu_token_aqui
TELEGRAM_BOT_USERNAME=tu_bot_username
```

**2. Modificar `application.properties`:**
```properties
# Usar variables de entorno
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/tutoriasdb}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}
telegram.bot.token=${TELEGRAM_BOT_TOKEN}
telegram.bot.username=${TELEGRAM_BOT_USERNAME}
```

**3. Agregar `.env` a `.gitignore`** (ya está incluido)

**4. En Windows PowerShell, cargar variables:**
```powershell
# Cargar desde archivo .env
Get-Content .env | ForEach-Object {
    $name, $value = $_.split('=')
    Set-Content env:\$name $value
}
```

**5. En Linux/Mac:**
```bash
export $(cat .env | xargs)
```

---

#### Paso 1.2: Proteger Swagger en Producción

**Modificar `application.properties`:**
```properties
# Deshabilitar Swagger en producción
springdoc.swagger-ui.enabled=${SWAGGER_ENABLED:true}
springdoc.api-docs.enabled=${SWAGGER_ENABLED:true}

# En producción, usar:
# SWAGGER_ENABLED=false
```

**O proteger con autenticación básica** (ver Fase 2)

---

### FASE 2: Autenticación JWT (Recomendado)

#### Paso 2.1: Agregar Dependencias

**Modificar `pom.xml` - Agregar después de las dependencias existentes:**

```xml
<!-- Spring Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<!-- JWT -->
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

#### Paso 2.2: Crear Entidad Usuario

**Crear `src/main/java/com/amaru/chatbottelegram/model/Usuario.java`:**
```java
package com.amaru.chatbottelegram.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    @Column(nullable = false)
    private String role; // ESTUDIANTE, TUTOR, ADMIN
    
    @Column(nullable = false)
    private Boolean enabled = true;
}
```

#### Paso 2.3: Configurar SecurityConfig

**Ya está creado en `SecurityConfig.java`**, pero necesitas:

1. **Descomentar la línea del filtro JWT** cuando implementes `JwtAuthenticationFilter`
2. **Ajustar los roles** según tus necesidades

#### Paso 2.4: Implementar UserDetailsService

**Crear `src/main/java/com/amaru/chatbottelegram/security/CustomUserDetailsService.java`:**

```java
package com.amaru.chatbottelegram.security;

import com.amaru.chatbottelegram.model.Usuario;
import com.amaru.chatbottelegram.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.getRole())
                .disabled(!usuario.getEnabled())
                .build();
    }
}
```

#### Paso 2.5: Crear Repository para Usuario

**Crear `src/main/java/com/amaru/chatbottelegram/repository/UsuarioRepository.java`:**

```java
package com.amaru.chatbottelegram.repository;

import com.amaru.chatbottelegram.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}
```

#### Paso 2.6: Actualizar SecurityConfig

**Modificar `SecurityConfig.java` para incluir el filtro:**

```java
@Autowired
private JwtAuthenticationFilter jwtAuthenticationFilter;

// En securityFilterChain, descomentar:
http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
```

#### Paso 2.7: Agregar PasswordEncoder

**En `SecurityConfig.java`, agregar:**

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
```

---

### FASE 3: Validación y Sanitización

#### Paso 3.1: Validar URLs de Google Drive

**Crear `src/main/java/com/amaru/chatbottelegram/validation/GoogleDriveUrlValidator.java`:**

```java
package com.amaru.chatbottelegram.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class GoogleDriveUrlValidator implements ConstraintValidator<ValidGoogleDriveUrl, String> {
    
    private static final Pattern GOOGLE_DRIVE_PATTERN = Pattern.compile(
        "https://drive\\.google\\.com/(file/d/|open\\?id=)[a-zA-Z0-9_-]+"
    );

    @Override
    public boolean isValid(String url, ConstraintValidatorContext context) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        return GOOGLE_DRIVE_PATTERN.matcher(url).matches();
    }
}
```

**Crear anotación `@ValidGoogleDriveUrl`:**

```java
package com.amaru.chatbottelegram.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = GoogleDriveUrlValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidGoogleDriveUrl {
    String message() default "URL de Google Drive inválida";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
```

**Usar en `Recurso.java`:**
```java
@ValidGoogleDriveUrl
@Column(nullable = false, length = 500)
private String urlGoogleDrive;
```

---

### FASE 4: Rate Limiting

#### Paso 4.1: Agregar Dependencia

**En `pom.xml`:**
```xml
<dependency>
    <groupId>com.github.vladimir-bukhtoyarov</groupId>
    <artifactId>bucket4j-core</artifactId>
    <version>8.7.0</version>
</dependency>
```

#### Paso 4.2: Crear Rate Limiter

**Crear `src/main/java/com/amaru/chatbottelegram/config/RateLimitingConfig.java`:**

```java
package com.amaru.chatbottelegram.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class RateLimitingConfig {

    @Bean
    public Bucket createBucket() {
        // Permitir 100 requests por minuto
        Bandwidth limit = Bandwidth.classic(100, Refill.intervally(100, Duration.ofMinutes(1)));
        return Bucket.builder()
                .addLimit(limit)
                .build();
    }
}
```

---

## 📝 CHECKLIST DE IMPLEMENTACIÓN

### Prioridad Alta (Hacer Ahora):
- [ ] ✅ Mover credenciales a variables de entorno
- [ ] ✅ Crear `.gitignore` con `.env`
- [ ] ✅ Proteger Swagger en producción
- [ ] ✅ Agregar validación de entrada en DTOs

### Prioridad Media (Próximos Pasos):
- [ ] ⬜ Agregar dependencias de Spring Security y JWT
- [ ] ⬜ Crear entidad Usuario y Repository
- [ ] ⬜ Implementar UserDetailsService
- [ ] ⬜ Configurar SecurityConfig completamente
- [ ] ⬜ Implementar endpoints de login/registro
- [ ] ⬜ Agregar @PreAuthorize a controllers

### Prioridad Baja (Mejoras):
- [ ] ⬜ Implementar rate limiting
- [ ] ⬜ Agregar logging de seguridad
- [ ] ⬜ Validar URLs de Google Drive
- [ ] ⬜ Configurar HTTPS
- [ ] ⬜ Implementar refresh tokens

---

## 🔐 CONFIGURACIÓN MÍNIMA RECOMENDADA

### Para Desarrollo:
1. Variables de entorno para credenciales ✅
2. Validación básica de entrada ✅
3. Swagger protegido con usuario/contraseña

### Para Producción:
1. Todo lo anterior +
2. Autenticación JWT completa
3. HTTPS obligatorio
4. Rate limiting activo
5. Logging de seguridad
6. Monitoreo y alertas

---

## ⚠️ IMPORTANTE: Antes de Implementar JWT

**Las clases de seguridad están creadas pero comentadas porque:**

1. **Faltan dependencias** - Debes agregar las dependencias de JWT al `pom.xml`
2. **Falta entidad Usuario** - Debes crear la tabla y entidad Usuario
3. **Falta UserDetailsService** - Debes implementar la autenticación real
4. **Falta endpoint de login** - El AuthController es solo un ejemplo

**Para activar la seguridad:**
1. Agrega las dependencias
2. Crea la entidad Usuario
3. Implementa UserDetailsService
4. Descomenta las líneas en SecurityConfig
5. Prueba el login

---

## 🆘 ¿Necesitas Ayuda?

Si quieres que implemente alguna parte específica, dime:
- ¿Quieres JWT completo o solo protección básica?
- ¿Tienes usuarios en la BD o necesitas crearlos?
- ¿Qué nivel de seguridad necesitas?

