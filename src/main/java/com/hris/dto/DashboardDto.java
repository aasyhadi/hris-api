package com.hris.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardDto {

    private long totalEmployees;
    private long activeEmployees;
    private long resignedEmployees;

    private long totalDepartments;
    private long totalPositions;

    private long totalActivities;
}