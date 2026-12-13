
package com.example.auditlogging.service;

import com.example.auditlogging.context.UserContext;
import com.example.auditlogging.entity.Employee;
import com.example.auditlogging.repository.EmployeeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public Employee createEmployee(Employee employee) {
        try {
            UserContext.setCurrentUser("admin");
            return employeeRepository.save(employee);
        } finally {
            UserContext.clear();
        }
    }

    @Transactional
    public Employee updateEmployee(Long id, Employee details) {
        try {
            UserContext.setCurrentUser("admin");

            Employee employee = employeeRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Employee not found"));

            employee.setName(details.getName());
            employee.setDepartment(details.getDepartment());
            employee.setSalary(details.getSalary());

            return employeeRepository.save(employee);

        } finally {
            UserContext.clear();
        }
    }

    @Transactional
    public void deleteEmployee(Long id) {
        try {
            UserContext.setCurrentUser("admin");

            Employee employee = employeeRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Employee not found"));

            employeeRepository.delete(employee);

        } finally {
            UserContext.clear();
        }
    }
}
