package com.example.testingcapstone2.Advice;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.ApiResponse.ApiResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.sql.SQLIntegrityConstraintViolationException;

@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {

    //API Exception
    @ExceptionHandler(value=ApiException.class)
    public ResponseEntity<?> ApiException(ApiException e){
        return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
    }

    //Validation
    @ExceptionHandler(value=MethodArgumentNotValidException.class)
    public ResponseEntity<?> MethodArgumentNotValidException(MethodArgumentNotValidException e){
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return ResponseEntity.status(400).body(new ApiResponse(message));
    }

    //Validation for @PathVariable @RequestParam errors
    @ExceptionHandler(value=ConstraintViolationException.class)
    public ResponseEntity<?> ConstraintViolationException(ConstraintViolationException e){
        return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
    }

    //Wrong JSON
    @ExceptionHandler(value=HttpMessageNotReadableException.class)
    public ResponseEntity<?> HttpMessageNotReadableException(HttpMessageNotReadableException e){
        return ResponseEntity.status(400).body(new ApiResponse("Invalid JSON request"));
    }

    // Wrong HTTP method
    @ExceptionHandler(value=HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> HttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e){
        return ResponseEntity.status(405).body(new ApiResponse("Method not allowed"));
    }

    //Wrong url type
    @ExceptionHandler(value=MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> MethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e){
        return ResponseEntity.status(400).body(new ApiResponse("Invalid parameter type"));
    }

    //endpoint not found
    @ExceptionHandler(value=NoResourceFoundException.class)
    public ResponseEntity<?> NoResourceFoundException(NoResourceFoundException e){
        return ResponseEntity.status(404).body(new ApiResponse("Endpoint not found"));
    }

    //JPA  not found
    @ExceptionHandler(value= EntityNotFoundException.class)
    public ResponseEntity<?> EntityNotFoundException(EntityNotFoundException e){
        return ResponseEntity.status(404).body(new ApiResponse("Entity not found"));
    }

    //Illegal arguments in logic
    @ExceptionHandler(value= IllegalArgumentException.class)
    public ResponseEntity<?> IllegalArgumentException(IllegalArgumentException e){
        return ResponseEntity.status(400).body(new ApiResponse(e.getMessage()));
    }

    //Null pointer
    @ExceptionHandler(value=NullPointerException.class)
    public ResponseEntity<?> NullPointerException(NullPointerException e){
        return ResponseEntity.status(500).body(new ApiResponse("Missing data"));
    }

    // Unique duplicate
    @ExceptionHandler(value=DuplicateKeyException.class)
    public ResponseEntity<?> DuplicateKeyException(DuplicateKeyException e){
        return ResponseEntity.status(400).body(new ApiResponse("Duplicate value "));
    }

    //Foreign key violations
    @ExceptionHandler(value=DataIntegrityViolationException.class)
    public ResponseEntity<?> DataIntegrityViolationException(DataIntegrityViolationException e){
        return ResponseEntity.status(409).body(new ApiResponse("Database integrity error"));
    }

    //Unexpected error
    @ExceptionHandler(value=RuntimeException.class)
    public ResponseEntity<?> RuntimeException(RuntimeException e){
        return ResponseEntity.status(500).body(new ApiResponse("Unexpected server error"));
    }

    @ExceptionHandler(value = SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<?> SQLIntegrityConstraintViolationException(java.sql.SQLIntegrityConstraintViolationException e){
        return ResponseEntity.status(409).body(new ApiResponse(e.getMessage()));
    }

}
