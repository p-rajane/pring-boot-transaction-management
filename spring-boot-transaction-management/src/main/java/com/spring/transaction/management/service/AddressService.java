package com.spring.transaction.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.transaction.management.model.Address;
import com.spring.transaction.management.repository.AddressRepository;

@Service
public class AddressService {
	
	@Autowired
	AddressRepository addressRepository;
	
	public Address addAddress(Address address) {
		return this.addressRepository.save(address);
	}

}
