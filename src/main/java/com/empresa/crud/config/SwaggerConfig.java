package com.empresa.crud.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API REST CRUD Seguro - Gestión de Empleados")
                        .version("1.0.0")
                        .description("""
                                API REST desarrollada con Spring Boot y Spring Security para la gestión segura de empleados.
                                
                                ### Características:
                                - Autenticación JWT
                                - Control de acceso basado en roles (ADMIN, USER)
                                - CRUD completo de empleados
                                - Documentación interactiva con Swagger
                                
                                ### Roles y Permisos:
                                - **ROLE_ADMIN**: Acceso completo (Create, Read, Update, Delete)
                                - **ROLE_USER**: Puede crear, leer y actualizar empleados (no puede eliminar)
                                - **Público**: Solo puede leer empleados (GET)
                                
                                ### Cómo usar la API:
                                1. Registra un nuevo usuario en `/api/auth/register` o usa las credenciales de prueba
                                2. Inicia sesión en `/api/auth/login` para obtener tu token JWT
                                3. Haz clic en el botón "Authorize" arriba y pega tu token
                                4. Ahora puedes probar todos los endpoints protegidos
                                
                                ### Usuarios de prueba:
                                - **Admin**: username: `admin`, password: `admin123`
                                - **Usuario normal**: username: `user`, password: `user123`
                                """)
                        .contact(new Contact()
                                .name("Soporte API")
                                .email("soporte@ejemplo.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Servidor de desarrollo local")
                ))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Ingresa el token JWT obtenido al iniciar sesión. " +
                                           "Formato: Bearer {token}")));
    }
}

