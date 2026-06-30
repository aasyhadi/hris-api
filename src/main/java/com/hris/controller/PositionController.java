package com.hris.controller;

import com.hris.dto.PositionDto;
import com.hris.entity.Position;
import com.hris.service.PositionService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class PositionController {

    private final PositionService service;

    public PositionController(
            PositionService service) {

        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public List<Position> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public Position getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public Position create(
            @Valid
            @RequestBody PositionDto dto) {

        return service.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public Position update(
            @PathVariable Long id,
            @Valid
            @RequestBody PositionDto dto) {

        return service.update(
                id,
                dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    public String delete(
            @PathVariable Long id) {

        service.delete(id);

        return "Position deleted successfully";
    }
}