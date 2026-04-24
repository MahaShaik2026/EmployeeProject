package com.example.demo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class EmployeeExceptionHandler {
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleAll(Exception ex) {
		return ResponseEntity.status(500).body(ex.getMessage());
	}

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<?> handleAll(EmployeeNotFoundException ex, HttpServletRequest req) {
		ErrorMsg obj = new ErrorMsg(ex.getMessage(), req.getRequestURI(), HttpStatus.NOT_FOUND.value(),
				System.currentTimeMillis());

		return new ResponseEntity<>(obj, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleAll(MethodArgumentNotValidException ex, HttpServletRequest req) {
		String exMsg = ex.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + " : " + error.getDefaultMessage()).findFirst()
				.orElse("Validation error");
		ErrorMsg obj = new ErrorMsg(exMsg, req.getRequestURI(), HttpStatus.BAD_REQUEST.value(),
				System.currentTimeMillis());

		return new ResponseEntity<>(obj, HttpStatus.BAD_REQUEST);
	}
}
