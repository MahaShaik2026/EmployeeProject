package com.example.demo.exceptions;

public class EmployeeNotFoundException extends RuntimeException {

	public EmployeeNotFoundException(String expMsg) {
		super(expMsg);
	}

}
