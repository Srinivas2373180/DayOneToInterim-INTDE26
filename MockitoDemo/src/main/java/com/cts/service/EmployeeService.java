package com.cts.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.cts.entity.Employee;
import com.cts.exception.EmployeeNotFoundException;
import com.cts.repository.EmployeeRepository;

@Service
public class EmployeeService {

	
    private EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Create
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Read All
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Read By Id
    public Employee getEmployeeById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee Not Found"));
    }

    // Update
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee =
                repository.findById(id)
                        .orElseThrow(() ->
                                new EmployeeNotFoundException("Employee Not Found"));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());

        return repository.save(existingEmployee);
    }

    // Delete
    public void deleteEmployee(Long id) {

        repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee Not Found"));

        repository.deleteById(id);
    }
}
