package com.hris.service;

import com.hris.dto.DepartmentDto;
import com.hris.entity.Department;
import com.hris.exception.ResourceNotFoundException;
import com.hris.repository.DepartmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(
            DepartmentRepository repository) {

        this.repository = repository;
    }

    public List<Department> getAll() {
        return repository.findAll();
    }

    public Department create(
            DepartmentDto dto) {

        Department department =
                new Department();

        department.setName(
                dto.getName());

        department.setDescription(
                dto.getDescription());

        return repository.save(
                department);
    }

    public Department getById(
            Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found"));
    }

    public Department update(
            Long id,
            DepartmentDto dto) {

        Department department =
                getById(id);

        department.setName(
                dto.getName());

        department.setDescription(
                dto.getDescription());

        return repository.save(
                department);
    }

    public void delete(
            Long id) {

        Department department =
                getById(id);

        repository.delete(
                department);
    }
}