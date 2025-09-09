package com.spring.transaction.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.transaction.management.model.Employee;
import com.spring.transaction.management.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/add")
	public ResponseEntity<?> saveEmployee(@RequestBody Employee employee) {
		try {
			Employee employeeSaved = employeeService.addEmployee(employee);
			return ResponseEntity.ok(employeeSaved);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Transaction failed: " + e.getMessage());
		}
	}
}
