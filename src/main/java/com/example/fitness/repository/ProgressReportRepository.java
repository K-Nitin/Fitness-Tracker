package com.example.fitness.repository;

import com.example.fitness.entity.ProgressReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressReportRepository extends JpaRepository<ProgressReport, Integer> {
    List<ProgressReport> findByUserId(Integer userId);
    Optional<ProgressReport> findByUserIdAndReportDate(Integer userId, LocalDate reportDate);
    List<ProgressReport> findByUserIdOrderByReportDateDesc(Integer userId);
}