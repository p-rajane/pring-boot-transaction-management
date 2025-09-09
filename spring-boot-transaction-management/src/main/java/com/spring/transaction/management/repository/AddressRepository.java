package com.spring.transaction.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.transaction.management.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

}
