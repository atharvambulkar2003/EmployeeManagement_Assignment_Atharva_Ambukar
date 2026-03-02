package com.atharva.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.atharva.EmployeeVO.EmployeeVO;
import com.atharva.controller.EmployeeController;
import com.atharva.dao.EmployeeDao;
import com.atharva.entity.EmployeeEntity;
import com.atharva.entity.EmployeeInfoEntity;
import com.atharva.model.EmployeeLoginModel;
import com.atharva.model.EmployeeSignupModel;
import com.atharva.model.EmployeeUpdateModel;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private EmployeeDao employeeDao;
	
	private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

	
	@Override
	public ResponseEntity<?> signupEmployee(EmployeeSignupModel employeeSignupModel) {
		logger.info("Signup method is called of Employee service");
		EmployeeEntity employeeEntity = modelMapper.map(employeeSignupModel, EmployeeEntity.class);
		EmployeeInfoEntity infoEntity = modelMapper.map(employeeSignupModel, EmployeeInfoEntity.class);
		employeeEntity.setEmployeeInfoEntity(infoEntity);
        infoEntity.setEmployeeEntity(employeeEntity);
        return employeeDao.signupEmployee(employeeEntity);
	}
	

	@Override
	public ResponseEntity<?> loginEmployee(EmployeeLoginModel employeeLoginModel) {
		logger.info("login method is called of Employee service");
		String username = employeeLoginModel.getUsername();
		String password = employeeLoginModel.getPassword();
		return employeeDao.loginEmployee(username,password);		
	}
	

	@Override
	public ResponseEntity<?> findEmployeeByUsername(String username) {
		logger.info("find by username method is called of Employee service");
		ResponseEntity<?> response = employeeDao.findEmployeeByUsername(username);
	    if (response.getStatusCode() == HttpStatus.OK) {
	        EmployeeEntity entity = (EmployeeEntity) response.getBody();
	        EmployeeVO employeeVo = modelMapper.map(entity, EmployeeVO.class);
	        return new ResponseEntity<>(employeeVo, HttpStatus.OK);
	    }
	    return response;
	}
	

	@Override
	public ResponseEntity<?> updateEmployee(EmployeeUpdateModel employeeUpdateModel) {
		logger.info("update employee method is called of Employee service");
		EmployeeEntity employeeEntity = modelMapper.map(employeeUpdateModel, EmployeeEntity.class);
		EmployeeInfoEntity infoEntity = modelMapper.map(employeeUpdateModel, EmployeeInfoEntity.class);
		employeeEntity.setEmployeeInfoEntity(infoEntity);
        infoEntity.setEmployeeEntity(employeeEntity);
        return employeeDao.updateEmployee(employeeEntity);
	}
	

	@Override
	public ResponseEntity<?> deleteEmployee(String username) {
		return employeeDao.deleteEmployee(username);
	}


	@Override
	public ResponseEntity<?> getAllEmployee() {
		logger.info("get all employee method is called of Employee service");
		ResponseEntity<?> response = employeeDao.getAllEmployee();
	    if (response.getStatusCode() == HttpStatus.OK) {
	        List<EmployeeEntity> entities = (List<EmployeeEntity>) response.getBody();
	        List<EmployeeVO> voList = entities.stream()
	            .map(entity -> modelMapper.map(entity, EmployeeVO.class))
	            .collect(Collectors.toList());
	        return new ResponseEntity<>(voList, HttpStatus.OK);
	    }

	    return response;
	}
	
}
