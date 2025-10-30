package com.restapi.employee.advice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.restapi.employee.exception.EmployeeNotFoundException;
import com.restapi.employee.exception.IllegalDeptArgumentException;
import com.restapi.employee.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
	// 1. Handle Employee Not Found
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex) {
        APIErrorResponse apiErrorResponse = new APIErrorResponse();
        apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .header("error-info", "employee not found")
                .body(apiErrorResponse);
    }
  // 2. Handle Invalid Department Exception
    @ExceptionHandler(IllegalDeptArgumentException.class)
    public ResponseEntity<APIErrorResponse> illegalDeptArgument(IllegalDeptArgumentException ex) {
        APIErrorResponse apiErrorResponse = new APIErrorResponse();
        apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setDateTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .header("error-info", "department is not valid")
                .body(apiErrorResponse);
    }
 // 3. Handle Validation Errors (from @Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> methodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
          .getFieldErrors()
          .forEach(error -> {
            String fieldName = error.getField(); // field name
            String message = error.getDefaultMessage(); // validation message
            errors.put(fieldName, message);
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .header("error-info", "argument is not valid")
                .body(errors);
    }
}

