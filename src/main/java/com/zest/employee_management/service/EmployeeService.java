package com.zest.employee_management.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.zest.employee_management.entity.Employee;

public interface EmployeeService {

	Employee addEmployee(Employee employee);

	List<Employee> getAllEmployees();

	Employee getEmployeeById(Long id);

	Employee updateEmployee(Long id, Employee employee);

	void deleteEmployee(Long id);

	Page<Employee> getEmployees(int page, int size, String sortBy);

}
