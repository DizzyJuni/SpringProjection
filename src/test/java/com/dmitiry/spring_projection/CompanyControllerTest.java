package com.dmitiry.spring_projection;

import com.dmitiry.spring_projection.controller.CompanyController;
import com.dmitiry.spring_projection.service.CompanyService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class CompanyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CompanyService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void successReturnAllEmployees() throws Exception {
        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].fullName").exists())
                .andExpect(jsonPath("$[0].position").exists())
                .andExpect(jsonPath("$[0].departmentName").exists());
    }

    @Test
    void successReturnEmployeesById() throws Exception {
        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").exists())
                .andExpect(jsonPath("$.position").exists())
                .andExpect(jsonPath("$.departmentName").exists());
    }

    @Test
    void successReturnEmployeeWithSalary() throws Exception {
        mockMvc.perform(get("/api/employees/1/salary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").exists())
                .andExpect(jsonPath("$.position").exists())
                .andExpect(jsonPath("$.departmentName").exists())
                .andExpect(jsonPath("$.salary").exists());
    }

    @Test
    void failReturnEmployeeById() throws Exception {
        mockMvc.perform(get("/api/employees/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
    }
}
