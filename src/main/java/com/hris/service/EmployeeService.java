package com.hris.service;

import com.hris.dto.EmployeeDto;
import com.hris.dto.EmployeeSummaryDto;
import com.hris.entity.Department;
import com.hris.entity.Employee;
import com.hris.entity.EmployeeStatus;
import com.hris.entity.Position;
import com.hris.exception.FileUploadException;
import com.hris.exception.ResourceNotFoundException;
import com.hris.repository.DepartmentRepository;
import com.hris.repository.EmployeeRepository;
import com.hris.repository.PositionRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;
    private final AuditLogService auditLogService;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            PositionRepository positionRepository,
            AuditLogService auditLogService
    ) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.positionRepository = positionRepository;
        this.auditLogService = auditLogService;
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found"));
    }

    public Employee create(EmployeeDto dto) {

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        Position position = positionRepository.findById(dto.getPositionId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Position not found"));

        Employee employee = new Employee();

        employee.setEmployeeNumber(dto.getEmployeeNumber());
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setHireDate(dto.getHireDate());
        employee.setSalary(dto.getSalary());
        employee.setPhotoUrl(dto.getPhotoUrl());

        employee.setStatus(
                EmployeeStatus.valueOf(dto.getStatus().toUpperCase())
        );

        employee.setDepartment(department);
        employee.setPosition(position);

        Employee savedEmployee =
                employeeRepository.save(employee);

        auditLogService.saveLog(
                "SYSTEM",
                "CREATE",
                "Employee",
                savedEmployee.getId()
        );

        return savedEmployee;
    }

    public Employee update(Long id, EmployeeDto dto) {

        Employee employee = getById(id);

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        Position position = positionRepository.findById(dto.getPositionId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Position not found"));

        employee.setEmployeeNumber(dto.getEmployeeNumber());
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setHireDate(dto.getHireDate());
        employee.setSalary(dto.getSalary());
        employee.setPhotoUrl(dto.getPhotoUrl());

        employee.setStatus(
                EmployeeStatus.valueOf(dto.getStatus().toUpperCase())
        );

        employee.setDepartment(department);
        employee.setPosition(position);

        Employee updatedEmployee =
                employeeRepository.save(employee);

        auditLogService.saveLog(
                "SYSTEM",
                "UPDATE",
                "Employee",
                updatedEmployee.getId()
        );

        return updatedEmployee;
    }

    public void delete(Long id) {
        Employee employee = getById(id);
        auditLogService.saveLog(
                "SYSTEM",
                "DELETE",
                "Employee",
                employee.getId()
        );
        employeeRepository.delete(employee);
    }

    public Page<Employee> search(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (keyword == null || keyword.isBlank()) {
            return employeeRepository.findAll(pageable);
        }

        return employeeRepository.findByFullNameContainingIgnoreCase(
                keyword,
                pageable
        );
    }

    public EmployeeSummaryDto getSummary() {

        long total = employeeRepository.count();

        long active = employeeRepository.countByStatus(
                EmployeeStatus.ACTIVE
        );

        long resigned = employeeRepository.countByStatus(
                EmployeeStatus.RESIGNED
        );

        return new EmployeeSummaryDto(
                total,
                active,
                resigned
        );
    }

    public Employee uploadPhoto(Long id, MultipartFile file) {

        Employee employee = getById(id);

        if (file.isEmpty()) {
            throw new FileUploadException("File cannot be empty");
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                (!contentType.equals("image/jpeg")
                        && !contentType.equals("image/png"))) {

            throw new FileUploadException(
                    "Only JPG and PNG files are allowed"
            );
        }

        long maxSize = 2 * 1024 * 1024;

        if (file.getSize() > maxSize) {
            throw new FileUploadException("Maximum file size is 2 MB");
        }

        String originalFileName = file.getOriginalFilename();

        if (originalFileName == null || !originalFileName.contains(".")) {
            throw new FileUploadException("Invalid file name");
        }

        try {
            String uploadDir = "uploads/employees/";

            String extension = originalFileName.substring(
                    originalFileName.lastIndexOf(".")
            );

            String fileName = UUID.randomUUID() + extension;

            Path filePath = Paths.get(uploadDir, fileName);

            Files.createDirectories(filePath.getParent());

            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            employee.setPhotoUrl("/uploads/employees/" + fileName);

            return employeeRepository.save(employee);

        } catch (IOException e) {
            throw new FileUploadException(
                    "Failed to upload employee photo"
            );
        }
    }
}