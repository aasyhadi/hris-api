package com.hris.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hris.dto.PositionDto;
import com.hris.entity.Department;
import com.hris.entity.Position;
import com.hris.service.PositionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PositionControllerTest {

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @Mock
    private PositionService positionService;

    @InjectMocks
    private PositionController positionController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        objectMapper = new ObjectMapper();

        mockMvc = MockMvcBuilders
                .standaloneSetup(positionController)
                .build();
    }

    @Test
    void shouldCreatePosition() throws Exception {

        PositionDto request = new PositionDto();
        request.setTitle("Backend Developer");
        request.setDescription("Java Spring Boot Developer");
        request.setDepartmentId(1L);

        Department department = new Department();
        department.setId(1L);
        department.setName("IT");

        Position position = new Position();
        position.setId(1L);
        position.setTitle("Backend Developer");
        position.setDescription("Java Spring Boot Developer");
        position.setDepartment(department);

        when(positionService.create(any(PositionDto.class)))
                .thenReturn(position);

        mockMvc.perform(
                        post("/api/positions")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk());
    }
}