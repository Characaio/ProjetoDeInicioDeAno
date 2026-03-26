package com.example.testeparaasaulas.APIRelatedStuff.Controllers;


import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

/*
@ControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleExceptio(Exception ex) {
        return ResponseEntity.status(500)
                .body(Map.of(
                        "message", ex.getMessage()
                ));
    }
}
*/