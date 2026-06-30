package com.hris.controller;

import com.hris.dto.DepartmentDto;
import com.hris.entity.Department;
import com.hris.service.DepartmentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(
            DepartmentService service) {

        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public List<Department> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public Department getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public Department create(
            @Valid
            @RequestBody DepartmentDto dto) {

        return service.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public Department update(
            @PathVariable Long id,
            @Valid
            @RequestBody DepartmentDto dto) {

        return service.update(
                id,
                dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public String delete(
            @PathVariable Long id) {

        service.delete(id);

        return "Department deleted successfully";
    }
}