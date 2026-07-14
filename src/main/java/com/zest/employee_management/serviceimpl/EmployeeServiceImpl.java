package com.zest.employee_management.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.zest.employee_management.entity.Employee;
import com.zest.employee_management.exception.EmployeeNotFoundException;
import com.zest.employee_management.repository.EmployeeRepository;
import com.zest.employee_management.service.EmployeeService;

//Implements actual the business logic for employee management operations.
@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	// Add employee
	@Override
	public Employee addEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	// list all employees
	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	// Get employee by ID
	@Override
	public Employee getEmployeeById(Long id) {

		return employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id : " + id));
	}

	// Update employee info
	@Override
	public Employee updateEmployee(Long id, Employee employee) {

		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id : " + id));

		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setPosition(employee.getPosition());
		existingEmployee.setSalary(employee.getSalary());
		existingEmployee.setDateOfJoining(employee.getDateOfJoining());

		return employeeRepository.save(existingEmployee);
	}

	// Delete employee
	@Override
	public void deleteEmployee(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id : " + id));

		employeeRepository.delete(employee);
	}

	// Get employee with pagination and sorting
	@Override
	public Page<Employee> getEmployees(int page, int size, String sortBy) {

		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

		return employeeRepository.findAll(pageable);
	}
}
