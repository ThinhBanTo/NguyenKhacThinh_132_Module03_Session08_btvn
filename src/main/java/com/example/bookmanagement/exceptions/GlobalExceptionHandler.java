package com.example.bookmanagement.exceptions;

import com.example.bookmanagement.models.dtos.res.ApiResponse;
import com.example.bookmanagement.models.dtos.res.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public ResponseEntity<?> handleResourceNotFoundException(ResourceNotFoundException e) {
        return ResponseEntity.status(404).body(
                ErrorResponse.builder()
                        .status("404")
                        .message(e.getMessage())
                        .build()
        );
    }
    @ExceptionHandler
    public ResponseEntity<?> handleBookAlreadyReturnedException(RuntimeException e) {
        return ResponseEntity.status(404).body(
                ErrorResponse.builder()
                        .status("400")
                        .message(e.getMessage())
                        .build()
        );
    }

    @ExceptionHandler
    public ResponseEntity<?> handleValidMethodException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(
                (error) -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(400).body(
                ApiResponse.builder()
                        .status("400")
                        .message("Fail Validations")
                        .data(errors)
                        .build()
        );
    }

    @ExceptionHandler
    public ResponseEntity<?> handleRemainExceptions(Exception e) {
        return ResponseEntity.status(500).body(
                ErrorResponse.builder()
                        .status("500")
                        .message("Server Errors")
                        .build()
        );
    }
}
