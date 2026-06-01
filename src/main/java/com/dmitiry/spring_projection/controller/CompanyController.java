package com.dmitiry.spring_projection.controller;

import com.dmitiry.spring_projection.entity.Employee;
import com.dmitiry.spring_projection.projection.EmployeeProjection;
import com.dmitiry.spring_projection.projection.EmployeeWithSalaryProjection;
import com.dmitiry.spring_projection.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CompanyController {

    private final CompanyService service;

    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeProjection>> findAll() {
        return ResponseEntity.ok(service.getEmployees());
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<EmployeeProjection> findById(@PathVariable ("id") Long id) {
        return ResponseEntity.ok(service.getEmployee(id));
    }

    @GetMapping("/employees/{id}/salary")
    public ResponseEntity<EmployeeWithSalaryProjection> findByIdWithSalary(@PathVariable ("id") Long id) {
        return ResponseEntity.ok(service.getEmployeeWithSalaryById(id));
    }

    @GetMapping("/employees/department/{departmentId}")
    public ResponseEntity<List<EmployeeWithSalaryProjection>> findByDepartment(@PathVariable ("departmentId") Long departmentId) {
        return ResponseEntity.ok(service.getEmployeeByDepartmentId(departmentId));
    }

    @GetMapping("/employees/search")
    public ResponseEntity<List<EmployeeWithSalaryProjection>> findByLastName(@RequestParam String name) {
        return ResponseEntity.ok(service.getEmployeesByLastName(name));
    }

    @GetMapping("/employees/salary-above")
    public ResponseEntity<List<EmployeeWithSalaryProjection>> findBySalaryAbove(@RequestParam BigDecimal salaryAbove) {
        return ResponseEntity.ok(service.getEmployeesWithSalaryAbove(salaryAbove));
    }

    @PostMapping("/employees")
    public ResponseEntity<EmployeeProjection> createEmployee(@RequestBody Employee employee) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createEmployee(employee));
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<EmployeeProjection> updateEmployee(@RequestBody Employee employee, @PathVariable ("id")Long id) {
        return ResponseEntity.ok(service.updateEmployee(id, employee));
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable ("id") Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}
