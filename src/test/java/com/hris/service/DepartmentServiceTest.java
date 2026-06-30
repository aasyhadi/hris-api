package com.hris.service;

import com.hris.dto.DepartmentDto;
import com.hris.entity.Department;
import com.hris.repository.DepartmentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    @Test
    void shouldCreateDepartment() {
        DepartmentDto request = new DepartmentDto();
        request.setName("IT");
        request.setDescription("Information Technology");

        Department savedDepartment = new Department();
        savedDepartment.setId(1L);
        savedDepartment.setName("IT");
        savedDepartment.setDescription("Information Technology");

        when(departmentRepository.save(any(Department.class)))
                .thenReturn(savedDepartment);

        Department result = departmentService.create(request);

        assertNotNull(result);
        assertEquals("IT", result.getName());
        assertEquals("Information Technology", result.getDescription());

        verify(departmentRepository, times(1))
                .save(any(Department.class));
    }

    @Test
    void shouldGetDepartmentById() {
        Department department = new Department();
        department.setId(1L);
        department.setName("Finance");
        department.setDescription("Finance Department");

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        Department result = departmentService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Finance", result.getName());

        verify(departmentRepository, times(1))
                .findById(1L);
    }
}