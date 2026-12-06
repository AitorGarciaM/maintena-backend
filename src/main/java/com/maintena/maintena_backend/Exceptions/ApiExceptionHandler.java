package com.maintena.maintena_backend.Exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice 
public class ApiExceptionHandler {

  @ExceptionHandler (DuplicateInternalIdException.class)
  public ResponseEntity handleDuplicatedInternalId(DuplicateInternalIdException exception) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", exception.getMessage()));
  }

  @ExceptionHandler (EquipmentNotFoundException.class)
  public ResponseEntity handleEquipmentNotFound(EquipmentNotFoundException exception) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
      "timestamp", Instant.now().toString(),
      "status", HttpStatus.NOT_FOUND,
      "message", exception.getMessage()
    ));
  }
}
