package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.exception.CustomerNotFoundException;
import com.cts.model.Customer;
import com.cts.repository.CustomerRepository;

import lombok.extern.slf4j.Slf4j;



@Slf4j
@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
    	
        log.info("getAllCustomers(-) started");
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        log.info("getCustomerById(-) started");
        return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));
    }

    public Customer saveCustomer(Customer customer) {
        log.info("saveCustomer(-) started");
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        log.info("deleteCustomer(-) started");
        customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));
    }
}