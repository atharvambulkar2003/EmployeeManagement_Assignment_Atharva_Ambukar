package com.atharva.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.atharva.model.EmployeeLoginModel;
import com.atharva.model.EmployeeSignupModel;
import com.atharva.model.EmployeeUpdateModel;
import com.atharva.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
	private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
 	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/signup")
	public ResponseEntity<?> signupEmployee(@RequestBody EmployeeSignupModel employeeSignupModel){
		logger.info("Signup method is called of Employee Controller");
		return employeeService.signupEmployee(employeeSignupModel);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> loginEmployee(@RequestBody EmployeeLoginModel employeeLoginModel){
		logger.info("login method is called of Employee Controller");
		return employeeService.loginEmployee(employeeLoginModel);
	}
	
	@GetMapping("/findbyusername/{username}")
	public ResponseEntity<?> findEmployeeByUsername(@PathVariable String username) {
		logger.info("find by username method is called of Employee Controller");
		return employeeService.findEmployeeByUsername(username);
	}
	
	@PutMapping("/update")
	public ResponseEntity<?> updateEmployee(@RequestBody EmployeeUpdateModel employeeUpdateModel){
		logger.info("update employee method is called of Employee Controller");
		return employeeService.updateEmployee(employeeUpdateModel);
	}
	
	@DeleteMapping("/delete/{username}")
	public ResponseEntity<?> deleteEmployee(@PathVariable String username){
		logger.info("delete employee method is called of Employee Controller");
		return employeeService.deleteEmployee(username);
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<?> findAllEmployee(){
		logger.info("find all method is called of Employee Controller");
		return employeeService.getAllEmployee();
	}
}
