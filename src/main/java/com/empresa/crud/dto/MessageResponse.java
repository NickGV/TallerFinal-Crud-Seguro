package com.empresa.crud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta con mensaje")
public class MessageResponse {

    @Schema(description = "Mensaje de respuesta", example = "Operación exitosa")
    private String message;
}

