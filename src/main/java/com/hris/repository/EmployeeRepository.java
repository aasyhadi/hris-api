package com.hris.repository;

import com.hris.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hris.entity.EmployeeStatus;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmployeeNumber(String employeeNumber);

    Page<Employee> findByFullNameContainingIgnoreCase(
            String fullName,
            Pageable pageable);

    long countByStatus(EmployeeStatus status);
}