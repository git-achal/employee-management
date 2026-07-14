package com.zest.employee_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zest.employee_management.entity.Employee;

// Database operations for employee entity
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
