package com.example.fitness.repository;

import com.example.fitness.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Integer> {
    List<Workout> findByCreatedBy(Integer createdBy);
    List<Workout> findByDifficulty(Workout.Difficulty difficulty);
}