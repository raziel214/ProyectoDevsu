package com.devsu.quimbaya.cuentas.infrastructure.web;

import com.devsu.quimbaya.cuentas.domain.exception.CuentaDuplicadaException;
import com.devsu.quimbaya.cuentas.domain.exception.CuentaNoEncontradaException;
import com.devsu.quimbaya.cuentas.domain.exception.MovimientoNoEncontradoException;
import com.devsu.quimbaya.cuentas.domain.exception.SaldoNoDisponibleException;
import com.devsu.quimbaya.cuentas.infrastructure.web.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * Manejo centralizado de excepciones. Traduce las excepciones de dominio y de
 * validación a respuestas HTTP consistentes ({@link ErrorResponse}).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** F3: retiro sin fondos → 422 con "Saldo no disponible". */
    @ExceptionHandler(SaldoNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> handleSaldo(SaldoNoDisponibleException ex, HttpServletRequest req) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage(), req);
    }

    /** Recurso inexistente → 404. */
    @ExceptionHandler({CuentaNoEncontradaException.class, MovimientoNoEncontradoException.class})
    public ResponseEntity<ErrorResponse> handleNoEncontrado(RuntimeException ex, HttpServletRequest req) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req);
    }

    /** Número de cuenta duplicado → 409. */
    @ExceptionHandler(CuentaDuplicadaException.class)
    public ResponseEntity<ErrorResponse> handleDuplicado(CuentaDuplicadaException ex, HttpServletRequest req) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), req);
    }

    /** Validación de campos (@Valid) → 400. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidacion(MethodArgumentNotValidException ex, HttpServletRequest req) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return build(HttpStatus.BAD_REQUEST, msg, req);
    }

    /** JSON malformado o enum inválido → 400. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleNoLegible(HttpMessageNotReadableException ex, HttpServletRequest req) {
        return build(HttpStatus.BAD_REQUEST, "Cuerpo de la petición inválido", req);
    }

    /** Cualquier otro error → 500. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex, HttpServletRequest req) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), req);
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message, HttpServletRequest req) {
        ErrorResponse body = new ErrorResponse(
                LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, req.getRequestURI());
        return ResponseEntity.status(status).body(body);
    }
}
