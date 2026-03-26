package com.example.testeparaasaulas.APIRelatedStuff.Beans;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handlerGeneric(Exception e){
        //erro 500
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "status",HttpStatus.INTERNAL_SERVER_ERROR,
                        "erro","Erro Interno",
                        "mensagem",e.getMessage(),
                        "data", LocalDateTime.now()
                ));
    }

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(org.springframework.web.bind.MethodArgumentNotValidException e){
        //erro 400
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "status", HttpStatus.BAD_REQUEST,
                        "erro", "Erro de Validação",
                        "mensagem",e.getMessage(),
                        "data", LocalDateTime.now()
                ));
    }
    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleJsonError(org.springframework.http.converter.HttpMessageNotReadableException e) {
        //erro 400
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "status", HttpStatus.BAD_REQUEST,
                        "erro", "JSON inválido",
                        "mensagem", e.getMessage(),
                        "data", LocalDateTime.now()
                ));
    }

}
