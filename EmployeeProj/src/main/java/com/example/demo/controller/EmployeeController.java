package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {

	private final EmployeeService service;

	@PostMapping
	public EmployeeDTO create(@Valid @RequestBody EmployeeDTO dto) {
		return service.create(dto);
	}

	@GetMapping
	public List<EmployeeDTO> getAll() {
		return service.getAll();
	}

	@GetMapping("/{id}")
	public EmployeeDTO getById(@PathVariable Long id) {
		return service.getById(id);
	}

	@PutMapping("/{id}")
	public EmployeeDTO update(@PathVariable Long id, @RequestBody EmployeeDTO dto) {
		return service.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "Deleted";
	}

	@GetMapping("/department/{dept}")
	public List<EmployeeDTO> byDept(@PathVariable String dept) {
		return service.getByDepartment(dept);
	}
}
