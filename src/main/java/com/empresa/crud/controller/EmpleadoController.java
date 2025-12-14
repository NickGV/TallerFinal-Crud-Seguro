package com.empresa.crud.controller;

import com.empresa.crud.dto.EmpleadoDTO;
import com.empresa.crud.dto.MessageResponse;
import com.empresa.crud.service.EmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@Tag(name = "Empleados", description = "Endpoints para gestión de empleados (CRUD)")
@CrossOrigin(origins = "*", maxAge = 3600)
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping
    @Operation(summary = "Obtener todos los empleados", description = "Retorna la lista de todos los empleados. Este endpoint es público.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de empleados obtenida exitosamente",
                content = @Content(schema = @Schema(implementation = EmpleadoDTO.class)))
    })
    public ResponseEntity<List<EmpleadoDTO>> getAllEmpleados() {
        List<EmpleadoDTO> empleados = empleadoService.getAllEmpleados();
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener empleado por ID", description = "Retorna un empleado específico por su ID. Este endpoint es público.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Empleado encontrado",
                content = @Content(schema = @Schema(implementation = EmpleadoDTO.class))),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<?> getEmpleadoById(
            @Parameter(description = "ID del empleado") @PathVariable Integer id) {
        try {
            EmpleadoDTO empleado = empleadoService.getEmpleadoById(id);
            return ResponseEntity.ok(empleado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new MessageResponse("Error: " + e.getMessage()));
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Crear nuevo empleado", 
               description = "Crea un nuevo empleado. Requiere rol USER o ADMIN.",
               security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Empleado creado exitosamente",
                content = @Content(schema = @Schema(implementation = EmpleadoDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "401", description = "No autenticado"),
        @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    public ResponseEntity<?> createEmpleado(@Valid @RequestBody EmpleadoDTO empleadoDTO) {
        try {
            EmpleadoDTO nuevoEmpleado = empleadoService.createEmpleado(empleadoDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEmpleado);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Error: " + e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Actualizar empleado", 
               description = "Actualiza los datos de un empleado existente. Requiere rol USER o ADMIN.",
               security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Empleado actualizado exitosamente",
                content = @Content(schema = @Schema(implementation = EmpleadoDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "401", description = "No autenticado"),
        @ApiResponse(responseCode = "403", description = "No autorizado"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<?> updateEmpleado(
            @Parameter(description = "ID del empleado") @PathVariable Integer id,
            @Valid @RequestBody EmpleadoDTO empleadoDTO) {
        try {
            EmpleadoDTO empleadoActualizado = empleadoService.updateEmpleado(id, empleadoDTO);
            return ResponseEntity.ok(empleadoActualizado);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Error: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar empleado", 
               description = "Elimina un empleado. Solo usuarios con rol ADMIN pueden realizar esta acción.",
               security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Empleado eliminado exitosamente"),
        @ApiResponse(responseCode = "401", description = "No autenticado"),
        @ApiResponse(responseCode = "403", description = "No autorizado - Se requiere rol ADMIN"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<?> deleteEmpleado(
            @Parameter(description = "ID del empleado") @PathVariable Integer id) {
        try {
            empleadoService.deleteEmpleado(id);
            return ResponseEntity.ok(new MessageResponse("Empleado eliminado exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Error: " + e.getMessage()));
        }
    }

    @GetMapping("/search/nombre")
    @Operation(summary = "Buscar empleados por nombre", description = "Busca empleados que coincidan con el nombre proporcionado. Este endpoint es público.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Búsqueda exitosa",
                content = @Content(schema = @Schema(implementation = EmpleadoDTO.class)))
    })
    public ResponseEntity<List<EmpleadoDTO>> searchByNombre(
            @Parameter(description = "Nombre a buscar") @RequestParam String nombre) {
        List<EmpleadoDTO> empleados = empleadoService.searchEmpleadosByNombre(nombre);
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/search/cargo")
    @Operation(summary = "Buscar empleados por cargo", description = "Busca empleados por cargo exacto. Este endpoint es público.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Búsqueda exitosa",
                content = @Content(schema = @Schema(implementation = EmpleadoDTO.class)))
    })
    public ResponseEntity<List<EmpleadoDTO>> searchByCargo(
            @Parameter(description = "Cargo a buscar") @RequestParam String cargo) {
        List<EmpleadoDTO> empleados = empleadoService.searchEmpleadosByCargo(cargo);
        return ResponseEntity.ok(empleados);
    }
}

