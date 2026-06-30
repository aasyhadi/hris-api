package com.hris.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hris.dto.EmployeeDto;
import com.hris.entity.Department;
import com.hris.entity.Employee;
import com.hris.entity.EmployeeStatus;
import com.hris.entity.Position;
import com.hris.service.EmployeeService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EmployeeControllerTest {

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController employeeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        objectMapper = new ObjectMapper();
        objectMapper.findAndRegisterModules();

        mockMvc = MockMvcBuilders
                .standaloneSetup(employeeController)
                .build();
    }

    @Test
    void shouldCreateEmployee() throws Exception {

        EmployeeDto request = new EmployeeDto();
        request.setEmployeeNumber("EMP001");
        request.setFullName("Budi Santoso");
        request.setEmail("budi@hris.com");
        request.setPhone("08123456789");
        request.setHireDate(LocalDate.now());
        request.setSalary(BigDecimal.valueOf(5000000));
        request.setStatus("ACTIVE");
        request.setDepartmentId(1L);
        request.setPositionId(1L);

        Department department = new Department();
        department.setId(1L);
        department.setName("IT");

        Position position = new Position();
        position.setId(1L);
        position.setTitle("Backend Developer");

        Employee employee = new Employee();
        employee.setId(1L);
        employee.setEmployeeNumber("EMP001");
        employee.setFullName("Budi Santoso");
        employee.setDepartment(department);
        employee.setPosition(position);
        employee.setStatus(EmployeeStatus.ACTIVE);

        when(employeeService.create(any(EmployeeDto.class)))
                .thenReturn(employee);

        mockMvc.perform(
                        post("/api/employees")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(
                                        objectMapper.writeValueAsString(request)
                                )
                )
                .andExpect(status().isOk());
    }
}