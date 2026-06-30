package com.hris.repository;

import com.hris.entity.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    Page<AuditLog> findByUsernameContainingIgnoreCaseOrActionContainingIgnoreCaseOrEntityNameContainingIgnoreCase(
            String username,
            String action,
            String entityName,
            Pageable pageable
    );

    Page<AuditLog> findByUsernameContainingIgnoreCaseAndActionContainingIgnoreCase(
            String username,
            String action,
            Pageable pageable
    );

    Page<AuditLog> findByCreatedAtBetween(
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable
    );

    @Query("""
        SELECT a FROM AuditLog a
        WHERE (:keyword IS NULL OR
              LOWER(a.username) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
              LOWER(a.action) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
              LOWER(a.entityName) LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND (:username IS NULL OR LOWER(a.username) LIKE LOWER(CONCAT('%', :username, '%')))
        AND (:action IS NULL OR LOWER(a.action) LIKE LOWER(CONCAT('%', :action, '%')))
        AND (:startDate IS NULL OR a.createdAt >= :startDate)
        AND (:endDate IS NULL OR a.createdAt <= :endDate)
        """)
    Page<AuditLog> searchAdvanced(
            @Param("keyword") String keyword,
            @Param("username") String username,
            @Param("action") String action,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable
    );


}