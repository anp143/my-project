package com.inventorymanagementsystem1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventorymanagementsystem1.model.Customer;
import com.inventorymanagementsystem1.repo.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    public Customer addCustomer(Customer c) {
        return repo.save(c);
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Customer updateCustomer(Long id, Customer newCustomer) {
        Customer c = repo.findById(id).orElseThrow(() -> new RuntimeException("Customer not Found"));
        c.setName(newCustomer.getName());
        c.setPhone(newCustomer.getPhone());
        c.setAddress(newCustomer.getAddress());
        return repo.save(c);
    }

    public void deleteCustomer(Long id) {
        repo.deleteById(id);
    }
}
