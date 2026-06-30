package com.hris.dto;

public class EmployeeSummaryDto {

    private long totalEmployees;
    private long activeEmployees;
    private long resignedEmployees;

    public EmployeeSummaryDto(
            long totalEmployees,
            long activeEmployees,
            long resignedEmployees) {

        this.totalEmployees = totalEmployees;
        this.activeEmployees = activeEmployees;
        this.resignedEmployees = resignedEmployees;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public long getActiveEmployees() {
        return activeEmployees;
    }

    public long getResignedEmployees() {
        return resignedEmployees;
    }
}