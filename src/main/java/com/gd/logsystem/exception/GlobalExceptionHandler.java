package com.gd.logsystem.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                fieldErrors.put(error.getField(), error.getDefaultMessage())
        );

        // Collect global (class-level) validation messages (e.g. from @ChronologicalDates)
        String globalErrors = ex.getBindingResult().getGlobalErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .filter(msg -> msg != null && !msg.isEmpty())
                .collect(Collectors.joining(", "));

        if (!globalErrors.isEmpty()) {
            // Return a consistent GeneralErrorResponse containing the message
            com.gd.logsystem.dto.GeneralErrorResponse errorResponse = new com.gd.logsystem.dto.GeneralErrorResponse(globalErrors);
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }

        return ResponseEntity.badRequest().body(fieldErrors);
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<com.gd.logsystem.dto.GeneralErrorResponse> handleBindException(BindException ex) {
        // Class-level constraints and model attribute validation errors (e.g. @ChronologicalDates)
        String errors = ex.getBindingResult().getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .filter(msg -> msg != null && !msg.isEmpty())
                .collect(Collectors.joining(", "));

        if (errors.isEmpty()) {
            errors = "Validation failed";
        }

        com.gd.logsystem.dto.GeneralErrorResponse errorResponse = new com.gd.logsystem.dto.GeneralErrorResponse(errors);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {

        Map<String, String> errorResponse = new HashMap<>();
        String paramName = ex.getName();
        String requiredType = ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "Unknown";
        String invalidValue = ex.getValue() != null ? ex.getValue().toString() : "null";

        // Custom message for UUID
        if (ex.getRequiredType() != null && ex.getRequiredType().equals(UUID.class)) {
            errorResponse.put("error", "Invalid UUID Format");
            errorResponse.put("message", String.format(
                    "The path variable '%s' has an invalid format. Expected a UUID.", paramName
            ));
        }
        // Custom message for Instant
        else if (ex.getRequiredType() != null && ex.getRequiredType().equals(Instant.class)) {
            errorResponse.put("error", "Invalid Date-Time Format");
            errorResponse.put("message", String.format(
                    "Parameter '%s' has invalid format. Expected ISO date-time (e.g., 2023-10-29T10:00:00Z).", paramName
            ));
        }
        // Generic message for other types
        else {
            errorResponse.put("error", "Invalid Parameter Type");
            errorResponse.put("message", String.format(
                    "Parameter '%s' must be of type '%s'.", paramName, requiredType
            ));
        }

        errorResponse.put("invalidValue", invalidValue);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(
            ConstraintViolationException ex) {

        String errors = ex.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));

        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("error", "Validation Failed");
        errorResponse.put("message", errors);

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}