package com.devsu.quimbaya.cuentas.infrastructure.web.dto;

import java.time.LocalDateTime;

/**
 * Cuerpo estándar de error del API. Lo construye el {@code GlobalExceptionHandler}.
 */
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
