package com.atharva.dao;

import org.springframework.http.ResponseEntity;

import com.atharva.entity.EmployeeEntity;

public interface EmployeeDao {

	ResponseEntity<?> signupEmployee(EmployeeEntity employeeEntity);

	ResponseEntity<?> loginEmployee(String username, String password);

	ResponseEntity<?> findEmployeeByUsername(String username);

	ResponseEntity<?> updateEmployee(EmployeeEntity employeeEntity);

	ResponseEntity<?> deleteEmployee(String username);

	ResponseEntity<?> getAllEmployee();

}