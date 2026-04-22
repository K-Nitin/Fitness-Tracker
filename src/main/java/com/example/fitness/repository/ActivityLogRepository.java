package com.example.fitness.repository;

import com.example.fitness.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Integer> {
    List<ActivityLog> findByUserId(Integer userId);
    List<ActivityLog> findByUserIdAndActivityDateBetween(Integer userId, LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT SUM(a.caloriesBurned) FROM ActivityLog a WHERE a.userId = ?1")
    Double getTotalCaloriesByUserId(Integer userId);
}