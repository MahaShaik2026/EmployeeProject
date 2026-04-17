package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.EmployeeDto;

@RestController
@RequestMapping("/employee")
public class EmployeController {

	@GetMapping("/data")
	String getEmployeeById(@RequestParam String name) {
		return "Employee details: " + name;
	}

	@PostMapping("/saveData")
	String save(@RequestBody EmployeeDto dto) {
		return dto.getName()+" "+dto.getSalary()+" "+dto.getPhNO();
	}
}
