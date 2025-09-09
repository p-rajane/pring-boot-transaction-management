package com.spring.transaction.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.transaction.management.model.Address;
import com.spring.transaction.management.model.Employee;
import com.spring.transaction.management.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;

	@Autowired
	AddressService addressService;

	@Transactional(rollbackOn = Exception.class)
	public Employee addEmployee(Employee employee) throws Exception {
		Employee savedEmployee = this.employeeRepository.save(employee);

		Address address = new Address();
		address.setId(employee.getId().longValue());
		address.setAddress("Varanasi");
		address.setEmployee(employee);

		if (null == address.getId()) {
			throw new RuntimeException("Simulated Exception: Forcing rollback!");
		}

		this.addressService.addAddress(address);
		return savedEmployee;
	}

}
