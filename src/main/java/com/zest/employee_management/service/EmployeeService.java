package com.zest.employee_management.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.zest.employee_management.entity.Employee;

// Business operations for managing employee records.
public interface EmployeeService {

	// Add new employee
	Employee addEmployee(Employee employee);

	// list all employees
	List<Employee> getAllEmployees();

	// Get employee by ID
	Employee getEmployeeById(Long id);

	// Update employee info
	Employee updateEmployee(Long id, Employee employee);

	// Delete employee
	void deleteEmployee(Long id);

	// Get employee with pagination and sorting
	Page<Employee> getEmployees(int page, int size, String sortBy);

}
