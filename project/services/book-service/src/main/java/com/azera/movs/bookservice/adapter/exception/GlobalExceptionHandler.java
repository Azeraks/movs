package com.azera.movs.bookservice.adapter.exception;

import com.azera.movs.bookservice.adapter.dto.ErrorResponse;
import com.azera.movs.bookservice.application.service.exception.LibraryEntryNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LibraryEntryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleLibraryEntryNotFoundException(LibraryEntryNotFoundException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(e.getMessage()));
    }
}
