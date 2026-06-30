package com.hris.repository;

import com.hris.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository
        extends JpaRepository<Position, Long> {
}