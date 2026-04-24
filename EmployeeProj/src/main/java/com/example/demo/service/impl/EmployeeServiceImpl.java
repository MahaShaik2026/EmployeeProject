package com.example.demo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Employee;
import com.example.demo.exceptions.EmployeeNotFoundException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository repo;

	private EmployeeDTO toDTO(Employee emp) {
		EmployeeDTO dto = new EmployeeDTO();
		
		dto.setName(emp.getName());
		dto.setEmail(emp.getEmail());
		dto.setDepartment(emp.getDepartment());
		dto.setSalary(emp.getSalary());
		return dto;
	}

	private Employee toEntity(EmployeeDTO dto) {
		Employee emp = new Employee();
		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setDepartment(dto.getDepartment());
		emp.setSalary(dto.getSalary());
		return emp;
	}

	@Override
	public EmployeeDTO create(EmployeeDTO dto) {
		log.info("Creating employee: {}", dto);
		Employee saved = repo.save(toEntity(dto));
		return toDTO(saved);
	}

	@Override
	public List<EmployeeDTO> getAll() {
		log.info("Fetching all employees");
		return repo.findAll().stream().map(this::toDTO).toList();
	}

	@Override
	public EmployeeDTO getById(Long id) {
		log.info("Fetching employee by id: {}", id);
		Employee emp = repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
		return toDTO(emp);
	}

	@Override
	public EmployeeDTO update(Long id, EmployeeDTO dto) {
		log.info("Updating employee: {}", id);

		Employee emp = repo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));

		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setDepartment(dto.getDepartment());
		emp.setSalary(dto.getSalary());

		Employee updated = repo.save(emp);
		return toDTO(updated);
	}

	@Override
	public void delete(Long id) {
		log.info("Deleting employee: {}", id);
		repo.deleteById(id);
	}

	@Override
	public List<EmployeeDTO> getByDepartment(String department) {
		log.info("Fetching employees by department: {}", department);
		return repo.findByDepartment(department).stream().map(this::toDTO).toList();
	}
}
