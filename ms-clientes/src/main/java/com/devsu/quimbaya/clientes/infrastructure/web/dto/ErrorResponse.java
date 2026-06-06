package com.devsu.quimbaya.clientes.infrastructure.web.dto;

import java.time.LocalDateTime;

/**
 * Cuerpo estándar de error del API (RFC-7807 simplificado).
 * Lo construye el {@code GlobalExceptionHandler}.
 */
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
