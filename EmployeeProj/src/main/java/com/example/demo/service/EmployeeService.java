package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.EmployeeDTO;

public interface EmployeeService {
	EmployeeDTO create(EmployeeDTO dto);

	List<EmployeeDTO> getAll();

	EmployeeDTO getById(Long id);

	EmployeeDTO update(Long id, EmployeeDTO dto);

	void delete(Long id);

	List<EmployeeDTO> getByDepartment(String department);
}
