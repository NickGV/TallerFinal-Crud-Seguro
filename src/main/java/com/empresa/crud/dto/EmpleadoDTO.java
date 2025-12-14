package com.empresa.crud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos de un empleado")
public class EmpleadoDTO {

    @Schema(description = "ID del empleado", example = "1")
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    @Schema(description = "Nombre completo del empleado", example = "Juan Pérez")
    private String nombre;

    @NotBlank(message = "El cargo es obligatorio")
    @Schema(description = "Cargo del empleado", example = "Desarrollador Senior")
    private String cargo;

    @NotNull(message = "El salario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El salario debe ser mayor a 0")
    @Schema(description = "Salario del empleado", example = "3500.50")
    private BigDecimal salario;
}

