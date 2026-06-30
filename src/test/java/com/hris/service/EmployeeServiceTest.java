package com.hris.service;

import com.hris.dto.EmployeeDto;
import com.hris.entity.Department;
import com.hris.entity.Employee;
import com.hris.entity.Position;
import com.hris.repository.DepartmentRepository;
import com.hris.repository.EmployeeRepository;
import com.hris.repository.PositionRepository;
import com.hris.entity.EmployeeStatus;
import com.hris.exception.ResourceNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private PositionRepository positionRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void shouldCreateEmployee() {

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

        Employee savedEmployee = new Employee();
        savedEmployee.setId(1L);
        savedEmployee.setFullName("Budi Santoso");
        savedEmployee.setEmail("budi@hris.com");
        savedEmployee.setPhone("08123456789");
        savedEmployee.setHireDate(request.getHireDate());
        savedEmployee.setDepartment(department);
        savedEmployee.setPosition(position);
        savedEmployee.setStatus(EmployeeStatus.ACTIVE);
        savedEmployee.setSalary(BigDecimal.valueOf(5000000));

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(positionRepository.findById(1L))
                .thenReturn(Optional.of(position));

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(savedEmployee);

        Employee result = employeeService.create(request);

        assertNotNull(result);
        assertEquals("Budi Santoso", result.getFullName());
        assertEquals("IT", result.getDepartment().getName());
        assertEquals("Backend Developer", result.getPosition().getTitle());

        verify(employeeRepository, times(1))
                .save(any(Employee.class));
    }

    @Test
    void shouldGetEmployeeById() {

        Employee employee = new Employee();
        employee.setId(1L);
        employee.setFullName("Siti Aminah");
        employee.setEmail("siti@hris.com");

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee result = employeeService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Siti Aminah", result.getFullName());

        verify(employeeRepository, times(1))
                .findById(1L);
    }

    @Test
    void shouldGetEmployeeSummary() {

        when(employeeRepository.count())
                .thenReturn(10L);

        when(employeeRepository.countByStatus(EmployeeStatus.ACTIVE))
                .thenReturn(8L);

        when(employeeRepository.countByStatus(EmployeeStatus.RESIGNED))
                .thenReturn(2L);

        var result = employeeService.getSummary();

        assertNotNull(result);
        assertEquals(10L, result.getTotalEmployees());
        assertEquals(8L, result.getActiveEmployees());
        assertEquals(2L, result.getResignedEmployees());

        verify(employeeRepository, times(1))
                .count();

        verify(employeeRepository, times(1))
                .countByStatus(EmployeeStatus.ACTIVE);

        verify(employeeRepository, times(1))
                .countByStatus(EmployeeStatus.RESIGNED);
    }

    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {

        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getById(99L)
        );

        verify(employeeRepository, times(1))
                .findById(99L);
    }

}