package com.hris.controller;

import com.hris.dto.DashboardDto;
import com.hris.response.ApiResponse;
import com.hris.service.DashboardService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(
            DashboardService service
    ) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<DashboardDto> getDashboard() {

        return new ApiResponse<>(
                true,
                "Dashboard data retrieved successfully",
                service.getDashboard()
        );
    }
}