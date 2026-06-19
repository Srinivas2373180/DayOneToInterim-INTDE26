package com.cts.repository;

import java.util.List;
import java.util.Optional;

import com.cts.entity.Employee;

public interface EmployeeRepository {

    Employee save(Employee employee);
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
    void deleteById(Long id);

}
