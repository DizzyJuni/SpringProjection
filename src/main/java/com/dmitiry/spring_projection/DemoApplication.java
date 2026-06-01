package com.dmitiry.spring_projection;

import com.dmitiry.spring_projection.entity.Department;
import com.dmitiry.spring_projection.entity.Employee;
import com.dmitiry.spring_projection.repository.DepartmentRepository;
import com.dmitiry.spring_projection.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(
            DepartmentRepository departmentRepo,
            EmployeeRepository employeeRepo) {

        return args -> {
            if (departmentRepo.count() > 0) {
                System.out.println("Данные уже существуют, пропускаем инициализацию");
                return;
            }

            System.out.println("Создаём тестовые данные");

            Department it = departmentRepo.save(
                    Department.builder().name("IT").build()
            );
            Department hr = departmentRepo.save(
                    Department.builder().name("HR").build()
            );
            Department finance = departmentRepo.save(
                    Department.builder().name("Finance").build()
            );

            employeeRepo.save(Employee.builder()
                    .firstName("Иван")
                    .lastName("Петров")
                    .position("Developer")
                    .salary(new BigDecimal("150000.00"))
                    .department(it)
                    .build());

            employeeRepo.save(Employee.builder()
                    .firstName("Мария")
                    .lastName("Сидорова")
                    .position("Team Lead")
                    .salary(new BigDecimal("200000.00"))
                    .department(it)
                    .build());

            employeeRepo.save(Employee.builder()
                    .firstName("Анна")
                    .lastName("Козлова")
                    .position("HR Manager")
                    .salary(new BigDecimal("120000.00"))
                    .department(hr)
                    .build());

            employeeRepo.save(Employee.builder()
                    .firstName("Петр")
                    .lastName("Иванов")
                    .position("Accountant")
                    .salary(new BigDecimal("130000.00"))
                    .department(finance)
                    .build());

            System.out.println("Тестовые данные загружены!");

            System.out.println("\n Проверка проекций:");
            employeeRepo.findAllProjected().forEach(p ->
                    System.out.println(p.getFullName() + " - " +
                            p.getPosition() + " - " +
                            p.getDepartmentName())
            );
        };
    }
}