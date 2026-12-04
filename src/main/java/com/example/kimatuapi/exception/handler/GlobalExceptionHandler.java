package com.example.kimatuapi.exception.handler;

import com.example.kimatuapi.exception.AnimalArgumentNotValidException;
import com.example.kimatuapi.exception.AnimalNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AnimalNotFoundException.class)
    public ResponseEntity<String> handleAnimalNotFoundException(
            AnimalNotFoundException e) {

        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(AnimalArgumentNotValidException.class)
    public ResponseEntity<String> handleAnimalArgumentNotValidException(
            AnimalArgumentNotValidException e) {

        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
