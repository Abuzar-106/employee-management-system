
package com.abuzar.ems.service;

import com.abuzar.ems.entity.Employee;
import com.abuzar.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import com.abuzar.ems.exception.EmployeeNotFoundException;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


import org.springframework.data.domain.Sort;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testGetAllEmployees() {

        Employee employee = new Employee(
                "Abuzar",
                "Khan",
                "abuzar@example.com",
                "IT",
                45000
        );

        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        List<Employee> employees = employeeService.getAllEmployees();

        assertEquals(1, employees.size());
        assertEquals("Abuzar", employees.get(0).getFirstName());

        verify(employeeRepository, times(1)).findAll();
    }

    @Test
void testSaveEmployee() {
    Employee employee = new Employee(
            "Rahul", "Sharma",
            "rahul@example.com", "HR", 40000
    );

    when(employeeRepository.save(employee)).thenReturn(employee);

    Employee savedEmployee = employeeService.saveEmployee(employee);

    assertNotNull(savedEmployee);
    assertEquals("Rahul", savedEmployee.getFirstName());
    assertEquals("rahul@example.com", savedEmployee.getEmail());

    verify(employeeRepository, times(1)).save(employee);
    }

    @Test
void testGetEmployeeById() {
    Employee employee = new Employee(
            "Abuzar", "Khan",
            "abuzar@example.com", "IT", 45000
    );

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

    Employee result = employeeService.getEmployeeById(1L);

    assertNotNull(result);
    assertEquals("Abuzar", result.getFirstName());

    verify(employeeRepository, times(1)).findById(1L);
    }

@Test
void testGetEmployeeByIdNotFound() {
    when(employeeRepository.findById(999L))
            .thenReturn(Optional.empty());

    assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.getEmployeeById(999L)
    );
    }


    @Test
void testDeleteEmployee() {

    Employee employee = new Employee(
            "Abuzar", "Khan",
            "abuzar@example.com", "IT", 45000
    );

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

    employeeService.deleteEmployee(1L);

    verify(employeeRepository, times(1)).findById(1L);
    verify(employeeRepository, times(1)).delete(employee);
    }


    @Test
void testUpdateEmployee() {
    Employee existingEmployee = new Employee(
            "Rahul", "Sharma",
            "rahul@example.com", "HR", 40000
    );

    Employee updatedEmployee = new Employee(
            "Rahul", "Sharma",
            "rahul@example.com", "IT", 50000
    );

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(existingEmployee));

    when(employeeRepository.save(existingEmployee))
            .thenReturn(updatedEmployee);

    Employee result = employeeService.updateEmployee(1L, updatedEmployee);

    assertEquals("IT", result.getDepartment());
    assertEquals(50000, result.getSalary());

    verify(employeeRepository, times(1)).findById(1L);
    verify(employeeRepository, times(1)).save(existingEmployee);
    }


    @Test
void testGetEmployeesByDepartment() {
    Employee employee = new Employee(
            "Abuzar", "Khan",
            "abuzar@example.com", "IT", 45000
    );

    when(employeeRepository.findByDepartment("IT"))
            .thenReturn(List.of(employee));

    List<Employee> result =
            employeeService.getEmployeesByDepartment("IT");

    assertEquals(1, result.size());
    assertEquals("IT", result.get(0).getDepartment());

    verify(employeeRepository, times(1))
            .findByDepartment("IT");
    }



    @Test
void testSearchEmployeesByName() {
    Employee employee = new Employee(
            "Abuzar", "Khan",
            "abuzar@example.com", "IT", 45000
    );

    when(employeeRepository.findByFirstNameContainingIgnoreCase("abu"))
            .thenReturn(new ArrayList<>(List.of(employee)));

    when(employeeRepository.findByLastNameContainingIgnoreCase("abu"))
            .thenReturn(new ArrayList<>());

    List<Employee> result =
            employeeService.searchEmployeesByName("abu");

    assertEquals(1, result.size());
    assertEquals("Abuzar", result.get(0).getFirstName());

    verify(employeeRepository, times(1))
            .findByFirstNameContainingIgnoreCase("abu");

    verify(employeeRepository, times(1))
            .findByLastNameContainingIgnoreCase("abu");
    }

    @Test
void testGetEmployeesWithPagination() {
    Employee employee = new Employee(
            "Abuzar", "Khan",
            "abuzar@example.com", "IT", 45000
    );

    Pageable pageable = PageRequest.of(0, 5);
    Page<Employee> employeePage =
            new PageImpl<>(List.of(employee));

    when(employeeRepository.findAll(pageable))
            .thenReturn(employeePage);

    Page<Employee> result =
            employeeService.getEmployeesWithPagination(pageable);

    assertEquals(1, result.getTotalElements());
    assertEquals(1, result.getContent().size());
    assertEquals("Abuzar", result.getContent().get(0).getFirstName());

    verify(employeeRepository, times(1)).findAll(pageable);
    }


    @Test
void testGetEmployeesSorted() {
    Employee employee = new Employee(
            "Abuzar", "Khan",
            "abuzar@example.com", "IT", 45000
    );

    List<Employee> employees = List.of(employee);

    Sort sort = Sort.by(Sort.Direction.DESC, "salary");

    when(employeeRepository.findAll(sort))
            .thenReturn(employees);

    List<Employee> result =
            employeeService.getEmployeesSorted("salary", "desc");

    assertEquals(1, result.size());
    assertEquals(45000, result.get(0).getSalary());

    verify(employeeRepository, times(1)).findAll(sort);
}
}
