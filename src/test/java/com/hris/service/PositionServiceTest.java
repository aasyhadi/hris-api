package com.hris.service;

import com.hris.dto.PositionDto;
import com.hris.entity.Department;
import com.hris.entity.Position;
import com.hris.repository.DepartmentRepository;
import com.hris.repository.PositionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PositionServiceTest {

    @Mock
    private PositionRepository positionRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private PositionService positionService;

    @Test
    void shouldCreatePosition() {
        PositionDto request = new PositionDto();
        request.setTitle("Backend Developer");
        request.setDescription("Java Spring Boot Developer");
        request.setDepartmentId(1L);

        Department department = new Department();
        department.setId(1L);
        department.setName("IT");

        Position savedPosition = new Position();
        savedPosition.setId(1L);
        savedPosition.setTitle("Backend Developer");
        savedPosition.setDescription("Java Spring Boot Developer");
        savedPosition.setDepartment(department);

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(positionRepository.save(any(Position.class)))
                .thenReturn(savedPosition);

        Position result = positionService.create(request);

        assertNotNull(result);
        assertEquals("Backend Developer", result.getTitle());
        assertEquals("IT", result.getDepartment().getName());

        verify(departmentRepository, times(1))
                .findById(1L);

        verify(positionRepository, times(1))
                .save(any(Position.class));
    }

    @Test
    void shouldGetPositionById() {
        Position position = new Position();
        position.setId(1L);
        position.setTitle("HR Manager");

        when(positionRepository.findById(1L))
                .thenReturn(Optional.of(position));

        Position result = positionService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("HR Manager", result.getTitle());

        verify(positionRepository, times(1))
                .findById(1L);
    }
}