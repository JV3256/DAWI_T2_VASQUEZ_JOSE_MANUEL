package pe.edu.cibertec.biblioteca;

import java.time.OffsetDateTime;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ApiExceptionHandler {
    public record ErrorResponse(OffsetDateTime timestamp, int status, String error, String message, String path) {}
    private ResponseEntity<ErrorResponse> response(HttpStatus status, String message, HttpServletRequest request) {
        return ResponseEntity.status(status).body(new ErrorResponse(OffsetDateTime.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI()));
    }
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorResponse> api(ApiException e, HttpServletRequest r) { return response(e.getStatus(), e.getMessage(), r); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> validation(MethodArgumentNotValidException e, HttpServletRequest r) {
        var error = e.getBindingResult().getFieldErrors().get(0);
        return response(HttpStatus.BAD_REQUEST, error.getField() + ": " + error.getDefaultMessage(), r);
    }
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ErrorResponse> badRequest(Exception e, HttpServletRequest r) { return response(HttpStatus.BAD_REQUEST, "Datos de entrada invalidos", r); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> conflict(DataIntegrityViolationException e, HttpServletRequest r) { return response(HttpStatus.CONFLICT, "Conflicto de datos: ISBN duplicado", r); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> internal(Exception e, HttpServletRequest r) { return response(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor", r); }
}
