package com.its.gestionelibreriadb.error;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
@ControllerAdvice

public class GlobalExceptionHandler {


    @ExceptionHandler(RisorsaNonTrovataException.class)
    public ResponseEntity<ErrorResponse> handleRisorsaNonTrovata(
            RisorsaNonTrovataException ex,
            HttpServletRequest request) {

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value()) // 404
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.NOT_FOUND);
    }

    // Gestore generico per qualsiasi altro errore imprevisto (es. NullPointerException, Database offline)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            HttpServletRequest request) {

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value()) // 500
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message("Si è verificato un errore interno al server. Riprova più tardi.")
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.INTERNAL_SERVER_ERROR);
    }





}





