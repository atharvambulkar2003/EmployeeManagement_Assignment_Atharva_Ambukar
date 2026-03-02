package com.atharva.service;

import org.springframework.http.ResponseEntity;

import com.atharva.model.EmployeeLoginModel;
import com.atharva.model.EmployeeSignupModel;
import com.atharva.model.EmployeeUpdateModel;

public interface EmployeeService {

	ResponseEntity<?> signupEmployee(EmployeeSignupModel employeeSignupModel);

	ResponseEntity<?> loginEmployee(EmployeeLoginModel employeeLoginModel);

	ResponseEntity<?> findEmployeeByUsername(String username);

	ResponseEntity<?> updateEmployee(EmployeeUpdateModel employeeUpdateModel);

	ResponseEntity<?> deleteEmployee(String username);

	ResponseEntity<?> getAllEmployee();

}