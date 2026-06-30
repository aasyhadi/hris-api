package com.hris.service;

import com.hris.entity.AuditLog;
import com.hris.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class AuditLogService {

    private final AuditLogRepository repository;

    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public AuditLog saveLog(
            String username,
            String action,
            String entityName,
            Long entityId
    ) {
        AuditLog log = new AuditLog();
        log.setUsername(username);
        log.setAction(action);
        log.setEntityName(entityName);
        log.setEntityId(entityId);
        log.setCreatedAt(LocalDateTime.now());

        return repository.save(log);
    }

    public List<AuditLog> getAll() {
        return repository.findAll();
    }

    public Page<AuditLog> search(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (keyword == null || keyword.isBlank()) {
            return repository.findAll(pageable);
        }

        return repository
                .findByUsernameContainingIgnoreCaseOrActionContainingIgnoreCaseOrEntityNameContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword,
                        pageable
                );
    }

    public Page<AuditLog> filter(
            String username,
            String action,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository
                .findByUsernameContainingIgnoreCaseAndActionContainingIgnoreCase(
                        username == null ? "" : username,
                        action == null ? "" : action,
                        pageable
                );
    }

    public Page<AuditLog> filterByDate(
            LocalDateTime startDate,
            LocalDateTime endDate,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findByCreatedAtBetween(
                startDate,
                endDate,
                pageable
        );
    }

    public Page<AuditLog> searchAdvanced(
            String keyword,
            String username,
            String action,
            LocalDateTime startDate,
            LocalDateTime endDate,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.searchAdvanced(
                keyword,
                username,
                action,
                startDate,
                endDate,
                pageable
        );
    }

}