package com.johnscodinglab.security_demo.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {


//    Default Exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handle(Exception e, HttpServletRequest request) {
        ErrorDetails errorDetails = ErrorDetails.builder()
                .path(request.getRequestURI())
                .message(e.getMessage())
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
