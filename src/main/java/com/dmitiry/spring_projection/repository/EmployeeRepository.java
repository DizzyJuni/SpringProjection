package com.dmitiry.spring_projection.repository;

import com.dmitiry.spring_projection.entity.Employee;
import com.dmitiry.spring_projection.projection.EmployeeProjection;
import com.dmitiry.spring_projection.projection.EmployeeShortProjection;
import com.dmitiry.spring_projection.projection.EmployeeWithSalaryProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    e.position AS position,
                    d.name AS departmentName
             FROM Employee e
             JOIN e.department d
            """)
    List<EmployeeProjection> findAllProjected();

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    e.position AS position,
                    d.name AS departmentName,
                    e.salary AS salary
             FROM Employee e
             JOIN e.department d
             WHERE e.id = :id
            """)
    Optional<EmployeeWithSalaryProjection> findByIdWithSalary(@Param("id") Long id);

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    e.position AS position,
                    d.name AS departmentName,
                    e.salary AS salary
             FROM Employee e
             JOIN e.department d
             WHERE d.id = :id
            """)
    List<EmployeeWithSalaryProjection> findAllWithSalaryByDepartmentId(@Param("id") Long id);

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    e.position AS position,
                    d.name AS departmentName,
                    e.salary AS salary
             FROM Employee e
             JOIN e.department d
             WHERE LOWER (e.lastName) = LOWER(:lastName)
            """)
    List<EmployeeWithSalaryProjection> findAllWithSalaryByLastName(@Param("lastName") String lastName);

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    e.position AS position,
                    d.name AS departmentName,
                    e.salary AS salary
             FROM Employee e
             JOIN e.department d
             WHERE e.salary > :minSalary
             ORDER BY e.salary DESC
            """)
    List<EmployeeWithSalaryProjection> findAllEmployeeThenSalaryMoreThan(@Param("minSalary") BigDecimal minSalary);

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    d.name AS departmentName
             FROM Employee e
             JOIN e.department d
            """)
    List<EmployeeShortProjection> findAllShortProjected();

    @Query("""
             SELECT e.firstName || ' ' || e.lastName AS fullName,
                    e.position AS position,
                    d.name AS departmentName
             FROM Employee e
             JOIN e.department d
             WHERE e.id = :id
            """)
    Optional<EmployeeProjection> findProjectionById(@Param("id") Long id);
}
