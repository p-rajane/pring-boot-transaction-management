package com.spring.transaction.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.transaction.management.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}
