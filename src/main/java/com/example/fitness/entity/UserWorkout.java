package com.example.fitness.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_workouts")
public class UserWorkout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_workout_id")
    private Integer userWorkoutId;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "workout_id", nullable = false)
    private Integer workoutId;

    @Column(name = "scheduled_date", nullable = false)
    private LocalDate scheduledDate;

    private Boolean completed = false;

    // Getters and Setters
    public Integer getUserWorkoutId() { return userWorkoutId; }
    public void setUserWorkoutId(Integer userWorkoutId) { this.userWorkoutId = userWorkoutId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getWorkoutId() { return workoutId; }
    public void setWorkoutId(Integer workoutId) { this.workoutId = workoutId; }

    public LocalDate getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDate scheduledDate) { this.scheduledDate = scheduledDate; }

    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
}