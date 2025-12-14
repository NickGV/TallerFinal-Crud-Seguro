# API REST CRUD Seguro con Spring Boot y Spring Security

API REST desarrollada con **Spring Boot 3.2** y **Spring Security** que implementa un CRUD completo para gestión de empleados con autenticación JWT y control de acceso basado en roles.

## 📋 Características

- ✅ Autenticación con JWT (JSON Web Tokens)
- ✅ Autorización basada en roles (ADMIN, USER)
- ✅ CRUD completo de empleados
- ✅ Encriptación de contraseñas con BCrypt
- ✅ Documentación interactiva con Swagger/OpenAPI
- ✅ Validación de datos
- ✅ Base de datos MySQL
- ✅ Arquitectura en capas (Controller, Service, Repository)

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** - Autenticación y autorización
- **Spring Data JPA** - Persistencia de datos
- **MySQL** - Base de datos
- **JWT (JJWT)** - Tokens de autenticación
- **Swagger/OpenAPI** - Documentación de API
- **Lombok** - Reducción de código boilerplate
- **Maven** - Gestión de dependencias

## 📁 Estructura del Proyecto

```
src/main/java/com/empresa/crud/
├── config/                      # Configuraciones
│   ├── SecurityConfig.java     # Configuración de Spring Security
│   ├── SwaggerConfig.java      # Configuración de Swagger
│   ├── JwtAuthenticationFilter.java
│   └── DataInitializer.java    # Datos iniciales
├── controller/                  # Controladores REST
│   ├── AuthController.java     # Endpoints de autenticación
│   └── EmpleadoController.java # Endpoints de empleados
├── dto/                         # Data Transfer Objects
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── JwtResponse.java
│   ├── EmpleadoDTO.java
│   └── MessageResponse.java
├── entity/                      # Entidades JPA
│   ├── Usuario.java
│   ├── Role.java
│   └── Empleado.java
├── repository/                  # Repositorios Spring Data
│   ├── UsuarioRepository.java
│   ├── RoleRepository.java
│   └── EmpleadoRepository.java
├── security/                    # Componentes de seguridad
│   ├── JwtTokenProvider.java
│   └── UserDetailsServiceImpl.java
├── service/                     # Servicios de negocio
│   ├── UsuarioService.java
│   └── EmpleadoService.java
└── CrudSeguroApplication.java  # Clase principal
```

## 🚀 Instalación y Configuración

### Requisitos Previos

- Java 17 o superior
- Maven 3.6+
- MySQL 8.0+
- (Opcional) Spring Tool Suite (STS) o IntelliJ IDEA

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd TallerFinal
```

### 2. Configurar la base de datos

1. Crear la base de datos en MySQL:

```sql
CREATE DATABASE crud_seguro;
```

2. (Opcional) Ejecutar el script de creación de tablas:

```bash
mysql -u root -p crud_seguro < database/backup.sql
```

> **Nota**: Las tablas se crearán automáticamente gracias a `spring.jpa.hibernate.ddl-auto=update`

3. Configurar las credenciales en `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=tu_contraseña
```

### 3. Compilar y ejecutar

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📚 Documentación de la API

### Swagger UI (Recomendado)

Accede a la documentación interactiva en:

```
http://localhost:8080/swagger-ui.html
```

### Usuarios de Prueba

La aplicación crea automáticamente dos usuarios al iniciar:

| Username | Password  | Rol        |
|----------|-----------|------------|
| `admin`  | `admin123`| ROLE_ADMIN |
| `user`   | `user123` | ROLE_USER  |

## 🔐 Endpoints de la API

### Autenticación

#### 1. Iniciar Sesión (Login)
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "admin",
  "roles": ["ROLE_ADMIN"]
}
```

#### 2. Registrar Usuario
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "nuevo_usuario",
  "password": "password123"
}
```

### Empleados (CRUD)

#### 1. Obtener todos los empleados (Público)
```http
GET /api/empleados
```

#### 2. Obtener empleado por ID (Público)
```http
GET /api/empleados/{id}
```

#### 3. Crear empleado (Requiere: USER o ADMIN)
```http
POST /api/empleados
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Juan Pérez",
  "cargo": "Desarrollador Senior",
  "salario": 3500.50
}
```

#### 4. Actualizar empleado (Requiere: USER o ADMIN)
```http
PUT /api/empleados/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Juan Pérez Actualizado",
  "cargo": "Desarrollador Lead",
  "salario": 4000.00
}
```

#### 5. Eliminar empleado (Requiere: ADMIN)
```http
DELETE /api/empleados/{id}
Authorization: Bearer {token}
```

#### 6. Buscar por nombre
```http
GET /api/empleados/search/nombre?nombre=Juan
```

#### 7. Buscar por cargo
```http
GET /api/empleados/search/cargo?cargo=Desarrollador
```

## 🔒 Control de Acceso

| Operación | Endpoint | Acceso |
|-----------|----------|--------|
| Ver empleados (GET) | `/api/empleados` | 🌐 Público |
| Crear empleado (POST) | `/api/empleados` | 👤 USER, ADMIN |
| Actualizar empleado (PUT) | `/api/empleados/{id}` | 👤 USER, ADMIN |
| Eliminar empleado (DELETE) | `/api/empleados/{id}` | 👑 ADMIN |
| Login/Register | `/api/auth/**` | 🌐 Público |

## 🧪 Pruebas con Postman

### 1. Importar colección

Puedes crear una colección en Postman con los siguientes pasos:

1. **Login** - Obtener token JWT
2. **Configurar Authorization** - Type: Bearer Token
3. **Probar endpoints** - CRUD de empleados

### 2. Ejemplo de flujo completo

1. **Login como ADMIN:**
   ```
   POST http://localhost:8080/api/auth/login
   Body: {"username": "admin", "password": "admin123"}
   ```

2. **Copiar el token** de la respuesta

3. **Crear empleado:**
   ```
   POST http://localhost:8080/api/empleados
   Headers: Authorization: Bearer {tu_token}
   Body: {"nombre": "Test User", "cargo": "Tester", "salario": 2500}
   ```

4. **Ver empleados:**
   ```
   GET http://localhost:8080/api/empleados
   (Sin autenticación necesaria)
   ```

5. **Actualizar empleado:**
   ```
   PUT http://localhost:8080/api/empleados/1
   Headers: Authorization: Bearer {tu_token}
   Body: {"nombre": "Test Updated", "cargo": "Senior Tester", "salario": 3000}
   ```

6. **Eliminar empleado (solo ADMIN):**
   ```
   DELETE http://localhost:8080/api/empleados/1
   Headers: Authorization: Bearer {tu_token}
   ```

## 🎯 Reglas de Negocio

1. **Autenticación**: JWT con expiración de 24 horas
2. **Contraseñas**: Encriptadas con BCrypt
3. **Roles**:
   - `ROLE_ADMIN`: Acceso total (Create, Read, Update, Delete)
   - `ROLE_USER`: Puede crear, leer y actualizar (no puede eliminar)
4. **Consultas públicas**: Cualquiera puede consultar empleados (GET)
5. **Registro**: Nuevos usuarios se registran con rol `ROLE_USER` por defecto

## 🔧 Configuración Adicional

### Cambiar puerto del servidor

En `application.properties`:
```properties
server.port=8081
```

### Cambiar tiempo de expiración del JWT

En `application.properties`:
```properties
jwt.expiration=3600000  # 1 hora en milisegundos
```

### Configurar logging

```properties
logging.level.com.empresa.crud=DEBUG
logging.level.org.springframework.security=DEBUG
```

## 📊 Modelo de Base de Datos

```
┌─────────────┐         ┌──────────────────┐         ┌──────────┐
│   usuarios  │────┬────│ roles_usuarios   │────┬────│  roles   │
├─────────────┤    │    ├──────────────────┤    │    ├──────────┤
│ id (PK)     │    │    │ usuario_id (FK)  │    │    │ id (PK)  │
│ username    │    └────│ rol_id (FK)      │────┘    │ nombre   │
│ password    │         └──────────────────┘         └──────────┘
│ enabled     │
│ created_at  │
│ updated_at  │
└─────────────┘

┌──────────────┐
│  empleados   │
├──────────────┤
│ id (PK)      │
│ nombre       │
│ cargo        │
│ salario      │
│ created_at   │
│ updated_at   │
└──────────────┘
```

## 🐛 Solución de Problemas

### Error: "Access Denied" al eliminar

**Causa**: Solo usuarios con rol ADMIN pueden eliminar empleados.
**Solución**: Usa las credenciales de admin (`admin` / `admin123`)

### Error de conexión a MySQL

**Causa**: Credenciales incorrectas o MySQL no está corriendo.
**Solución**: 
1. Verifica que MySQL esté corriendo
2. Revisa las credenciales en `application.properties`

### JWT Token expirado

**Causa**: El token tiene validez de 24 horas.
**Solución**: Haz login nuevamente para obtener un nuevo token.

## 📝 Licencia

Este proyecto es un ejercicio académico para el curso de Desarrollo de Software Seguro.

## 👥 Autor

Desarrollado como parte del Taller Final - Desarrollo de Software Seguro

---

## 📌 Notas Adicionales

- La aplicación usa **stateless authentication** con JWT
- Las contraseñas **nunca** se almacenan en texto plano
- Todos los endpoints protegidos validan el token en cada petición
- Se incluye manejo de errores y validación de datos
- Compatible con CORS para desarrollo frontend

---

**¡Listo para usar! 🚀**

Accede a Swagger UI para una experiencia interactiva: `http://localhost:8080/swagger-ui.html`

