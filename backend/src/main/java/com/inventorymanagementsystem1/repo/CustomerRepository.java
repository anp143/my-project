package com.inventorymanagementsystem1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystem1.model.Customer;

public interface CustomerRepository  extends JpaRepository<Customer, Long>{
	
}