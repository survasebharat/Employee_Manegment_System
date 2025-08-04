package com.nt.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Employee;
import com.nt.response.ApiResponse;
import com.nt.service.IEmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/emp-api")
@RequiredArgsConstructor
public class EmployeeController {

	private final IEmployeeService empService;

	@PostMapping
	public ResponseEntity<ApiResponse<Employee>> register(@RequestBody Employee emp) {
		Employee save = empService.save(emp);
		ApiResponse<Employee> apiResponse = ApiResponse.<Employee>builder().status(true)
				.message("Successfully Data Saved").data(save).build();
		return ResponseEntity.ok(apiResponse);
	}

	@PutMapping("/update/empId/{id}")
	public ResponseEntity<ApiResponse<Employee>> update(@PathVariable String id, @RequestBody Employee Emp) {
		Employee update = empService.update(id, Emp);
		ApiResponse<Employee> apiResponse = ApiResponse.<Employee>builder().status(true)
				.message("Employee updated Successfully.").data(update).build();
		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<ApiResponse<Employee>> findById(@PathVariable String id) {
		Employee emp = empService.getById(id);
		ApiResponse<Employee> apiResponse = ApiResponse.<Employee>builder().status(true)
				.message("Employee fetched by id.").data(emp).build();
		return ResponseEntity.ok(apiResponse);
	}

	@GetMapping("/getAll")
	public ResponseEntity<ApiResponse<Page<Employee>>> findAll(Pageable pageable) {
		Page<Employee> page = empService.getAll(pageable);
		ApiResponse<Page<Employee>> apiResponse = ApiResponse.<Page<Employee>>builder().status(true)
				.message("Successfully fetched all employee").data(page).build();
		return ResponseEntity.ok(apiResponse);
	}

	@DeleteMapping("/delete/id/{id}")
	public ResponseEntity<ApiResponse<Employee>> removeById(@PathVariable String id) {
		Employee emp = empService.deleteById(id);
		ApiResponse<Employee> apiResponse = ApiResponse.<Employee>builder().status(true)
				.message("Employee deleted by id.").data(emp).build();
		return ResponseEntity.ok(apiResponse);
	}
}
