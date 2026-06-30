package com.hris.service;

import com.hris.dto.PositionDto;
import com.hris.entity.Department;
import com.hris.entity.Position;
import com.hris.exception.ResourceNotFoundException;
import com.hris.repository.DepartmentRepository;
import com.hris.repository.PositionRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionService {

    private final PositionRepository positionRepository;
    private final DepartmentRepository departmentRepository;

    public PositionService(
            PositionRepository positionRepository,
            DepartmentRepository departmentRepository) {

        this.positionRepository = positionRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Position> getAll() {
        return positionRepository.findAll();
    }

    public Position getById(
            Long id) {

        return positionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Position not found"));
    }

    public Position create(
            PositionDto dto) {

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Department not found"));

        Position position =
                new Position();

        position.setTitle(
                dto.getTitle());

        position.setDescription(
                dto.getDescription());

        position.setDepartment(
                department);

        return positionRepository.save(
                position);
    }

    public Position update(
            Long id,
            PositionDto dto) {

        Position position =
                getById(id);

        Department department =
                departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Department not found"));

        position.setTitle(
                dto.getTitle());

        position.setDescription(
                dto.getDescription());

        position.setDepartment(
                department);

        return positionRepository.save(
                position);
    }

    public void delete(
            Long id) {

        Position position =
                getById(id);

        positionRepository.delete(
                position);
    }
}