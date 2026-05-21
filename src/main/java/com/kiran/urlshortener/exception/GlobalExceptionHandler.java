package com.kiran.urlshortener.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgumentException(IllegalArgumentException e){
        log.error(e.getMessage());

        ApiError apiError = new ApiError(e.getMessage());

        return ResponseEntity.status(400).body(apiError);

    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handleRuntimeException(RuntimeException e){
        log.error(e.getMessage());

        ApiError error = new ApiError(e.getMessage());

        return ResponseEntity.status(404).body(error);
    }

}
