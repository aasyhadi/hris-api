package com.hris.controller;

import com.hris.entity.AuditLog;
import com.hris.response.ApiResponse;
import com.hris.service.AuditLogService;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.List;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/activity-logs")
public class AuditLogController {

    private final AuditLogService service;

    public AuditLogController(AuditLogService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<AuditLog>> getAll() {
        return new ApiResponse<>(
                true,
                "Activity logs retrieved successfully",
                service.getAll()
        );
    }

    @GetMapping("/search")
    public ApiResponse<Page<AuditLog>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        return new ApiResponse<>(
                true,
                "Activity logs retrieved successfully",
                service.search(keyword, page, size, sortBy, direction)
        );
    }

    @GetMapping("/filter")
    public ApiResponse<Page<AuditLog>> filter(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String action,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        return new ApiResponse<>(
                true,
                "Activity logs filtered successfully",
                service.filter(username, action, page, size, sortBy, direction)
        );
    }

    @GetMapping("/date")
    public ApiResponse<Page<AuditLog>> filterByDate(
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        return new ApiResponse<>(
                true,
                "Activity logs filtered by date successfully",
                service.filterByDate(
                        LocalDateTime.parse(startDate),
                        LocalDateTime.parse(endDate),
                        page,
                        size,
                        sortBy,
                        direction
                )
        );
    }

    @GetMapping("/advanced")
    public ApiResponse<Page<AuditLog>> searchAdvanced(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String action,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        LocalDateTime start = startDate == null || startDate.isBlank()
                ? null
                : LocalDateTime.parse(startDate);

        LocalDateTime end = endDate == null || endDate.isBlank()
                ? null
                : LocalDateTime.parse(endDate);

        return new ApiResponse<>(
                true,
                "Activity logs retrieved successfully",
                service.searchAdvanced(
                        keyword,
                        username,
                        action,
                        start,
                        end,
                        page,
                        size,
                        sortBy,
                        direction
                )
        );
    }

}