package com.cts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception ex) {
        
        // JAVA 21 FEATURE: Pattern Matching for switch expressions
        return switch (ex) {
            case ProductNotFoundException e -> 
                new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
                
            case IllegalArgumentException e -> 
                new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
                
            default -> 
                new ResponseEntity<>("An unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR);
        };
    }
}
