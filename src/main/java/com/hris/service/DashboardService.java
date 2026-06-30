package com.hris.service;

import com.hris.dto.DashboardDto;
import com.hris.entity.EmployeeStatus;
import com.hris.repository.AuditLogRepository;
import com.hris.repository.DepartmentRepository;
import com.hris.repository.EmployeeRepository;
import com.hris.repository.PositionRepository;

import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;
    private final AuditLogRepository auditLogRepository;

    public DashboardService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            PositionRepository positionRepository,
            AuditLogRepository auditLogRepository
    ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.positionRepository = positionRepository;
        this.auditLogRepository = auditLogRepository;
    }

    public DashboardDto getDashboard() {

        return new DashboardDto(
                employeeRepository.count(),
                employeeRepository.countByStatus(EmployeeStatus.ACTIVE),
                employeeRepository.countByStatus(EmployeeStatus.RESIGNED),

                departmentRepository.count(),
                positionRepository.count(),

                auditLogRepository.count()
        );
    }
}