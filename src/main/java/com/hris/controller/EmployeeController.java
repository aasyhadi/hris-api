package com.hris.controller;

import com.hris.dto.EmployeeDto;
import com.hris.entity.Employee;
import com.hris.response.ApiResponse;
import com.hris.service.EmployeeService;
import com.hris.dto.EmployeeSummaryDto;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(
        name = "Employee Management",
        description = "Employee CRUD Operations")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(
            EmployeeService service) {

        this.service = service;
    }

    @Operation(
            summary = "Get All Employees",
            description = "Retrieve all employees")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<List<Employee>> getAll() {
        return new ApiResponse<>(
                true,
                "Employees retrieved successfully",
                service.getAll()
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<Employee> getById(
            @PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "Employee retrieved successfully",
                service.getById(id)
        );
    }

    @Operation(
            summary = "Create Employee",
            description = "Create new employee")
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<Employee> create(
            @Valid
            @RequestBody EmployeeDto dto) {

        return new ApiResponse<>(
                true,
                "Employee created successfully",
                service.create(dto)
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<Employee> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDto dto) {

        return new ApiResponse<>(
                true,
                "Employee updated successfully",
                service.update(id, dto)
        );
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<String> delete(
            @PathVariable Long id) {

        service.delete(id);

        return new ApiResponse<>(
                true,
                "Employee deleted successfully",
                null
        );
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<Page<Employee>> search(

            @RequestParam(required = false)
            String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction) {

        return new ApiResponse<>(
                true,
                "Employees retrieved successfully",
                service.search(
                        keyword,
                        page,
                        size,
                        sortBy,
                        direction)
        );
    }

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR', 'EMPLOYEE')")
    public ApiResponse<EmployeeSummaryDto> summary() {

        return new ApiResponse<>(
                true,
                "Summary retrieved successfully",
                service.getSummary()
        );
    }

    @PostMapping("/{id}/photo")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public ApiResponse<Employee> uploadPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        return new ApiResponse<>(
                true,
                "Employee photo uploaded successfully",
                service.uploadPhoto(id, file)
        );
    }

}