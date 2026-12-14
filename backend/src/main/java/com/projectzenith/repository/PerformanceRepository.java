package com.projectzenith.repository;

import com.projectzenith.entity.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PerformanceRepository extends JpaRepository<Performance, Long> {
    List<Performance> findAllByOrderByAiScoreDesc();
}