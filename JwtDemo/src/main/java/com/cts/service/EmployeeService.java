package com.cts.service;
import org.springframework.stereotype.Service;

import com.cts.dto.EmployeeRequestDTO;
import com.cts.dto.EmployeeResponseDTO;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.Employee;
import com.cts.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Save Employee
    public EmployeeResponseDTO save(EmployeeRequestDTO dto) {

        Employee employee = Employee.builder()
                .employeeName(dto.getEmployeeName())
                .department(dto.getDepartment())
                .salary(dto.getSalary())
                .build();

        Employee savedEmployee =
                employeeRepository.save(employee);

        return mapToDTO(savedEmployee);
    }

    // Find All Employees
    public List<EmployeeResponseDTO> findAll() {

        return employeeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // Find Employee By Id
    public EmployeeResponseDTO findById(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id : " + id));

        return mapToDTO(employee);
    }

    // Update Employee
    public EmployeeResponseDTO update(
            Long id,
            EmployeeRequestDTO dto) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id : " + id));

        employee.setEmployeeName(dto.getEmployeeName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return mapToDTO(updatedEmployee);
    }

    // Delete Employee
    public void delete(Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id : " + id));

        employeeRepository.delete(employee);
    }

    // Entity -> DTO Mapping
    private EmployeeResponseDTO mapToDTO(
            Employee employee) {

        return EmployeeResponseDTO.builder()
                .employeeId(employee.getEmployeeId())
                .employeeName(employee.getEmployeeName())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .build();
    }
}
