package com.example.fitness.repository;

import com.example.fitness.entity.UserWorkout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserWorkoutRepository extends JpaRepository<UserWorkout, Integer> {
    List<UserWorkout> findByUserId(Integer userId);
    List<UserWorkout> findByUserIdAndScheduledDate(Integer userId, LocalDate scheduledDate);
    List<UserWorkout> findByUserIdAndCompleted(Integer userId, Boolean completed);
}