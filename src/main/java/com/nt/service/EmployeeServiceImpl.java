package com.nt.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee;
import com.nt.exception.NotFoundException;
import com.nt.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {

	private final EmployeeRepository empRepo;

	@Override
	public Employee deleteById(String id) {
		Optional<Employee> opt = empRepo.findByIdAndIsActive(id,"Y");
		if(opt.isPresent()) {
			Employee employee = opt.get();
			employee.setIsActive("N");
			return empRepo.save(employee);
		}else {
			throw new NotFoundException("Invalid id");
		}
	}

	@Override
	public Page<Employee> getAll(Pageable pageable) {
		return empRepo.findByIsActive("Y",pageable);
	}

	@Override
	public Employee getById(String id) {
		Optional<Employee> opt = empRepo.findByIdAndIsActive(id,"Y");
		if(opt.isPresent()) {
			return opt.get();
		}else {
			throw new NotFoundException("Invalid id");
		}
	}

	@Override
	public Employee save(Employee emp) {
		emp.setId(UUID.randomUUID().toString());
		emp.setIsActive("Y");
		return empRepo.save(emp);
	}

	@Override
	public Employee update(String id, Employee emp) {
		Optional<Employee> opt = empRepo.findByIdAndIsActive(id,"Y");
		if(opt.isPresent()) {
			Employee employee = opt.get();
			employee.setName(emp.getName());
			employee.setAddr(emp.getAddr());
			employee.setDesg(emp.getDesg());
			employee.setSalaray(emp.getSalaray());
			employee.setPhNo(emp.getPhNo());
			Employee save = empRepo.save(employee);
			return save;
		}else {
			throw new NotFoundException("Invalid id");
		}
	}
}
