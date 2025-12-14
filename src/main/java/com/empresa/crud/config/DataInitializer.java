package com.empresa.crud.config;

import com.empresa.crud.entity.Role;
import com.empresa.crud.entity.Usuario;
import com.empresa.crud.repository.RoleRepository;
import com.empresa.crud.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        logger.info("Iniciando carga de datos iniciales...");

        // Crear roles si no existen
        createRoleIfNotExists("ROLE_ADMIN");
        createRoleIfNotExists("ROLE_USER");

        // Crear usuarios de prueba si no existen
        createUserIfNotExists("admin", "admin123", "ROLE_ADMIN");
        createUserIfNotExists("user", "user123", "ROLE_USER");

        logger.info("Carga de datos iniciales completada!");
        logger.info("═══════════════════════════════════════════════════════════");
        logger.info("Usuarios de prueba creados:");
        logger.info("  ADMIN   -> username: admin  | password: admin123");
        logger.info("  USER    -> username: user   | password: user123");
        logger.info("═══════════════════════════════════════════════════════════");
        logger.info("Documentación Swagger disponible en: http://localhost:8080/swagger-ui.html");
        logger.info("═══════════════════════════════════════════════════════════");
    }

    private void createRoleIfNotExists(String roleName) {
        if (!roleRepository.existsByNombre(roleName)) {
            Role role = new Role(roleName);
            roleRepository.save(role);
            logger.info("Rol creado: {}", roleName);
        } else {
            logger.debug("Rol ya existe: {}", roleName);
        }
    }

    private void createUserIfNotExists(String username, String password, String roleName) {
        if (!usuarioRepository.existsByUsername(username)) {
            Usuario usuario = new Usuario();
            usuario.setUsername(username);
            usuario.setPassword(passwordEncoder.encode(password));
            usuario.setEnabled(true);

            Role role = roleRepository.findByNombre(roleName)
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + roleName));
            usuario.addRole(role);

            usuarioRepository.save(usuario);
            logger.info("Usuario creado: {} con rol {}", username, roleName);
        } else {
            logger.debug("Usuario ya existe: {}", username);
        }
    }
}

