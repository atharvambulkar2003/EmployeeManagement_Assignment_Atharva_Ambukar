package com.atharva.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.atharva.entity.EmployeeEntity;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {
	Optional<EmployeeEntity> findByUsernameAndPassword(String username,String password);
	Optional<EmployeeEntity> findByUsername(String username);
	boolean existsByUsername(String username);
	@Transactional
    Long deleteByUsername(String username);
}
