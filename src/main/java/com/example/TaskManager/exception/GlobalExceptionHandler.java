package com.example.TaskManager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public ResponseEntity<Object> handleNotFound(ResourceNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponse(LocalDateTime.now(),404,ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    record ErrorResponse(LocalDateTime timestamp, int status, String message){}
}
