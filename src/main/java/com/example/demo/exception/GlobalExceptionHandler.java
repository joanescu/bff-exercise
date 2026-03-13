package com.example.demo.exception;

import java.net.ConnectException;
import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import feign.FeignException;
import feign.FeignException.NotFound;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, Object>> handleForbbiden(AccessDeniedException exception) {
        return buildResponse(HttpStatus.FORBIDDEN, "Access denied: You do not have permission to access this resource");
    }

    @ExceptionHandler({NoResourceFoundException.class, NotFound.class})
    public ResponseEntity<Map<String, Object>> handleNotFound(Exception exception) {
        return buildResponse(HttpStatus.NOT_FOUND, "The service you are trying to access does not exist");
    }

    @ExceptionHandler({
        FeignException.class, 
        ConnectException.class, 
        CallNotPermittedException.class 
    })
    public ResponseEntity<Map<String, Object>> handleServiceUnavailable(Exception exception) {
        return buildResponse(HttpStatus.SERVICE_UNAVAILABLE, "Service currently unavailable");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneric(Exception exception) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal BFF error");
    }

    private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of(
            "timestamp", LocalDateTime.now(),
            "status", status.value(),
            "message", message
        ));
    }
}
