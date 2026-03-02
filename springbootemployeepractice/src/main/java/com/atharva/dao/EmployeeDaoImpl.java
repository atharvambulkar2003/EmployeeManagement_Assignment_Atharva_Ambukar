package com.atharva.dao;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.atharva.controller.EmployeeController;
import com.atharva.entity.EmployeeEntity;
import com.atharva.exception.DbEmptyException;
import com.atharva.exception.UsernameAlreadyExistException;
import com.atharva.exception.UsernameNotFoundException;
import com.atharva.repository.EmployeeRepository;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

	private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
	
	@Autowired
	private EmployeeRepository employeeRepo;

	@Override
	public ResponseEntity<?> signupEmployee(EmployeeEntity employeeEntity) {
		logger.info("sign up employee method is called of Employee DAO");
		try {
			if (employeeRepo.existsByUsername(employeeEntity.getUsername())) {
				throw new UsernameAlreadyExistException("Username Already Exists");
			}
			EmployeeEntity savedEmployee = employeeRepo.save(employeeEntity);
			if (savedEmployee.getId() > 0) {
				return new ResponseEntity<String>("Employee added successfully", HttpStatus.ACCEPTED);
			} else {
				return new ResponseEntity<String>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (UsernameAlreadyExistException exception) {
			return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<?> loginEmployee(String username, String password) {
		logger.info("login employee method is called of Employee DAO");
		try {
			if (!employeeRepo.existsByUsername(username)) {
				throw new UsernameNotFoundException("Username not found");
			}
			Optional<EmployeeEntity> employee = employeeRepo.findByUsernameAndPassword(username, password);
			if (employee.isPresent()) {
				return new ResponseEntity<String>("Welcome, " + employee.get().getUsername(), HttpStatus.ACCEPTED);
			} else {
				return new ResponseEntity<String>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (UsernameNotFoundException exception) {
			return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<?> findEmployeeByUsername(String username) {
		logger.info("find by username employee method is called of Employee DAO");
		try {
			if (!employeeRepo.existsByUsername(username)) {
				throw new UsernameNotFoundException("Username not found");
			}
			Optional<EmployeeEntity> employeeEntity = employeeRepo.findByUsername(username);
			if(employeeEntity.isPresent()) {
				return new ResponseEntity<EmployeeEntity>(employeeEntity.get(),HttpStatus.OK);
			}else {
				return new ResponseEntity<String>("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}catch(UsernameNotFoundException exception) {
			return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@Override
	public ResponseEntity<?> updateEmployee(EmployeeEntity employeeEntity) {
		logger.info("update employee method is called of Employee DAO");
		try {
			if (!employeeRepo.existsByUsername(employeeEntity.getUsername())) {
				throw new UsernameNotFoundException("Username not found");
			}
			Optional<EmployeeEntity> existingEmployee = employeeRepo.findByUsername(employeeEntity.getUsername());
			if (existingEmployee.isPresent()) {
				EmployeeEntity employee = existingEmployee.get();
				employeeEntity.setId(employee.getId());
				employeeEntity.getEmployeeInfoEntity().setId(employee.getEmployeeInfoEntity().getId());
				employeeEntity.getEmployeeInfoEntity().setEmployeeEntity(employeeEntity);
				employeeRepo.save(employeeEntity);
				return new ResponseEntity<String>("Employee updated successfully", HttpStatus.OK);
			}
			return new ResponseEntity<String>("Error in updating employee", HttpStatus.INTERNAL_SERVER_ERROR);
		} catch (UsernameNotFoundException exception) {
			return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	@Override
	public ResponseEntity<?> deleteEmployee(String username) {
		logger.info("delete employee method is called of Employee DAO");
		try {
			if (!employeeRepo.existsByUsername(username)) {
				throw new UsernameNotFoundException("Username not found");
			}
			Long deleteCount = employeeRepo.deleteByUsername(username);
			if (deleteCount > 0) {
				return new ResponseEntity<String>("Employee deleted successfully", HttpStatus.OK);
			} else {
				return new ResponseEntity<String>("Failed to delete employee", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (UsernameNotFoundException exception) {
			return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	@Override
	public ResponseEntity<?> getAllEmployee() {
		logger.info("get all employee method is called of Employee DAO");
		try {
			List<EmployeeEntity> empList = employeeRepo.findAll();
			if(empList.isEmpty()) {
				throw new DbEmptyException("Database is empty");
			}
			return new ResponseEntity<List<EmployeeEntity>>(empList,HttpStatus.OK);
		}catch(DbEmptyException exception) {
			return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
		}
	}

}
