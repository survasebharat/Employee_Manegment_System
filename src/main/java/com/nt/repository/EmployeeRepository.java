package com.nt.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Employee;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee, String>{

	Optional<Employee> findByIdAndIsActive(String id, String string);

	Page<Employee> findByIsActive(String string, Pageable pageable);

}
