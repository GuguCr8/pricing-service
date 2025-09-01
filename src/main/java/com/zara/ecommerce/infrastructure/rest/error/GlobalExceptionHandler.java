package com.zara.ecommerce.infrastructure.rest.error;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.OffsetDateTime;
import java.util.List;

record ApiError(int status, String error, String message, String path,
                OffsetDateTime timestamp, List<String> details) {}

@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ApiError> onValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
    var details = ex.getBindingResult().getFieldErrors().stream()
        .map(fe -> fe.getField()+": "+fe.getDefaultMessage()).toList();
    return build(HttpStatus.BAD_REQUEST, "Validation error", req, details);
  }

  @ExceptionHandler(ConstraintViolationException.class)
  ResponseEntity<ApiError> onConstraint(ConstraintViolationException ex, HttpServletRequest req) {
    var details = ex.getConstraintViolations().stream()
        .map(v -> v.getPropertyPath()+": "+v.getMessage()).toList();
    return build(HttpStatus.BAD_REQUEST, "Constraint violation", req, details);
  }

  @ExceptionHandler(NoSuchPriceException.class)
  ResponseEntity<ApiError> onNoSuchPrice(NoSuchPriceException ex, HttpServletRequest req) {
    return build(HttpStatus.NOT_FOUND, ex.getMessage(), req, List.of());
  }

  private ResponseEntity<ApiError> build(HttpStatus status, String msg, HttpServletRequest req, List<String> details) {
    var body = new ApiError(status.value(), status.getReasonPhrase(), msg, req.getRequestURI(),
        OffsetDateTime.now(), details);
    return ResponseEntity.status(status).body(body);
  }
}
