package com.dmitiry.spring_projection.service;

import com.dmitiry.spring_projection.entity.Department;
import com.dmitiry.spring_projection.entity.Employee;
import com.dmitiry.spring_projection.projection.EmployeeProjection;
import com.dmitiry.spring_projection.projection.EmployeeShortProjection;
import com.dmitiry.spring_projection.projection.EmployeeWithSalaryProjection;
import com.dmitiry.spring_projection.repository.DepartmentRepository;
import com.dmitiry.spring_projection.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public EmployeeProjection createEmployee(Employee employee) {
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeRepository.findProjectionById(savedEmployee.getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Transactional(readOnly = true)
    public EmployeeProjection getEmployee(Long id) {
        return employeeRepository.findProjectionById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Transactional(readOnly = true)
    public List<EmployeeProjection> getEmployees() {
        return employeeRepository.findAllProjected();
    }

    @Transactional
    public EmployeeProjection updateEmployee(Long id, Employee employee) {
        Employee updateEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));

        updateEmployee.setFirstName(employee.getFirstName());
        updateEmployee.setLastName(employee.getLastName());
        updateEmployee.setPosition(employee.getPosition());
        updateEmployee.setSalary(employee.getSalary());

        if (employee.getDepartment() != null) {
            Department department = departmentRepository.findById(employee.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department with id "
                            + employee.getDepartment().getId()
                            + " not found"));
            updateEmployee.setDepartment(department);
        }

        employeeRepository.save(updateEmployee);

        return employeeRepository.findProjectionById(id)
                .orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));
    }

    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public EmployeeWithSalaryProjection getEmployeeWithSalaryById(Long id) {
        return employeeRepository.findByIdWithSalary(id)
                .orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));
    }

    @Transactional(readOnly = true)
    public List<EmployeeWithSalaryProjection> getEmployeeByDepartmentId(Long id) {
        return employeeRepository.findAllWithSalaryByDepartmentId(id);
    }

    @Transactional(readOnly = true)
    public List<EmployeeWithSalaryProjection> getEmployeesByLastName(String lastName) {
        return employeeRepository.findAllWithSalaryByLastName(lastName);
    }

    @Transactional(readOnly = true)
    public List<EmployeeWithSalaryProjection> getEmployeesWithSalaryAbove(BigDecimal minSalary) {
        return employeeRepository.findAllEmployeeThenSalaryMoreThan(minSalary);
    }

    @Transactional(readOnly = true)
    public List<EmployeeShortProjection> getEmployeesShortInfo() {
        return employeeRepository.findAllShortProjected();
    }

    @Transactional
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Transactional(readOnly = true)
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Transactional
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}
