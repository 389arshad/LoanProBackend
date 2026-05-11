package com.example.demo.globalExceptionHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> validationRelatedException(MethodArgumentNotValidException exception){
		Map<String, String> response = new HashMap<>();
		List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();
		fieldErrors.forEach((error) -> response.put(error.getField(), error.getDefaultMessage()));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		
	}
	
	@ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<?> handleConstraintViolation(ConstraintViolationException ex){

        Map<String,String> errors = new HashMap<>();

        ex.getConstraintViolations().forEach(error ->{
            errors.put(error.getPropertyPath().toString(), error.getMessage());
            System.out.print(error.getPropertyPath().toString());
            System.out.println(error.getMessage());
        }
        );

//		System.out.println(errors.get("mobile"));

        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
