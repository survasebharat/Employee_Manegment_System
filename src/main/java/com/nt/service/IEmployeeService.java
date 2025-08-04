package com.nt.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nt.entity.Employee;

public interface IEmployeeService {
	Employee save(Employee emp);
	Employee update(String id,Employee emp);
	Employee getById(String id);
	Page<Employee> getAll(Pageable pageable);
	Employee deleteById(String id);
}
