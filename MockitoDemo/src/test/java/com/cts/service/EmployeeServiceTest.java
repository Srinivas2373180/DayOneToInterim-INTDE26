package com.cts.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cts.entity.Employee;
import com.cts.exception.EmployeeNotFoundException;
import com.cts.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    private Employee employee;

    @BeforeEach
    void setup() {

        employee = Employee.builder()
                .id(1L)
                .name("Sam")
                .email("Sam@gmail.com")
                .salary(50000.0)
                .build();
    }

    // ==========================
    // CREATE TEST CASE
    // ==========================

    @Test
    void saveEmployeeTest() {

        when(repository.save(any(Employee.class)))
                .thenReturn(employee);

        Employee savedEmployee =
                service.saveEmployee(employee);

        assertNotNull(savedEmployee);
        assertEquals("Sam", savedEmployee.getName());

        verify(repository, times(1))
                .save(employee);
    }

    // ==========================
    // GET ALL TEST CASE
    // ==========================

   // @Disabled
    @Test
    void getAllEmployeesTest() {

        List<Employee> employeeList =
                Arrays.asList(
                        employee,
                        new Employee(2L,
                                "David",
                                "david@gmail.com",
                                60000.0)
                );

        when(repository.findAll())
                .thenReturn(employeeList);

        List<Employee> result =
                service.getAllEmployees();

        assertEquals(2, result.size());

        verify(repository, times(1))
                .findAll();
        
     //   System.out.println(result);
    }

    // ==========================
    // GET BY ID TEST CASE
    // ==========================


    //@Disabled
    @Test
    void getEmployeeByIdTest() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result =  service.getEmployeeById(1L);

        assertEquals("Sam", result.getName());

        verify(repository) .findById(1L);
    }

    // ==========================
    // GET BY ID EXCEPTION TEST
    // ==========================


    //@Disabled
    @Test
    void getEmployeeByIdNotFoundTest() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows( EmployeeNotFoundException.class,
                () -> service.getEmployeeById(1L));
    }

    // ==========================
    // UPDATE TEST CASE
    // ==========================


    //@Disabled
    @Test
    void updateEmployeeTest() {

        Employee updatedEmployee =
                Employee.builder()
                        .id(1L)
                        .name("Updated Sam")
                        .email("updated@gmail.com")
                        .salary(70000.0)
                        .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(repository.save(any(Employee.class)))
                .thenReturn(updatedEmployee);

        Employee result =
                service.updateEmployee(1L,
                        updatedEmployee);

        assertEquals("Updated Sam",result.getName());

        assertEquals(70000.0,result.getSalary());

        verify(repository) .findById(1L);

        verify(repository) .save(any(Employee.class));
    }

    // ==========================
    // DELETE TEST CASE
    // ==========================


   // @Disabled
    @Test
    void deleteEmployeeTest() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(employee));

        doNothing()
                .when(repository)
                .deleteById(1L);

        service.deleteEmployee(1L);

        verify(repository) .deleteById(1L);
    }

    // ==========================
    // DELETE EXCEPTION TEST
    // ==========================


//    @Disabled
    @Test
    void deleteEmployeeNotFoundTest() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class,
                () -> service.deleteEmployee(1L));
    }
}
