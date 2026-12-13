
package com.abuzar.ems.service;

import com.abuzar.ems.entity.Employee;
import com.abuzar.ems.exception.EmployeeNotFoundException;
import com.abuzar.ems.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add employee
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByDepartment(String department) {
    return employeeRepository.findByDepartment(department);
    }

    public List<Employee> searchEmployeesByName(String name) {
    List<Employee> employees = employeeRepository
            .findByFirstNameContainingIgnoreCase(name);

    employees.addAll(employeeRepository
            .findByLastNameContainingIgnoreCase(name));

    return employees;
    }

    // Get employee by ID
   
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(
                "Employee not found with ID: " + id
        ));
    }

// }

    // Update employee
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = getEmployeeById(id);

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setSalary(employeeDetails.getSalary());

        return employeeRepository.save(employee);
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }


    public Page<Employee> getEmployeesWithPagination(Pageable pageable) {
    return employeeRepository.findAll(pageable);
    }


    public List<Employee> getEmployeesSorted(String field, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(field).descending()
            : Sort.by(field).ascending();

    return employeeRepository.findAll(sort);
    }
}
