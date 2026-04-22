package com.example.fitness.service;

import com.example.fitness.entity.Workout;
import com.example.fitness.entity.UserWorkout;
import com.example.fitness.repository.WorkoutRepository;
import com.example.fitness.repository.UserWorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class WorkoutService {
    @Autowired
    private WorkoutRepository workoutRepository;
    
    @Autowired
    private UserWorkoutRepository userWorkoutRepository;

    public Workout createWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    public Optional<Workout> getWorkoutById(Integer id) {
        return workoutRepository.findById(id);
    }

    public List<Workout> getWorkoutsByCreator(Integer createdBy) {
        return workoutRepository.findByCreatedBy(createdBy);
    }

    public List<Workout> getWorkoutsByDifficulty(Workout.Difficulty difficulty) {
        return workoutRepository.findByDifficulty(difficulty);
    }

    public UserWorkout scheduleWorkout(Integer userId, Integer workoutId, LocalDate date) {
        UserWorkout userWorkout = new UserWorkout();
        userWorkout.setUserId(userId);
        userWorkout.setWorkoutId(workoutId);
        userWorkout.setScheduledDate(date);
        return userWorkoutRepository.save(userWorkout);
    }

    public List<UserWorkout> getUserSchedule(Integer userId) {
        return userWorkoutRepository.findByUserId(userId);
    }

    public UserWorkout completeWorkout(Integer userWorkoutId) {
        Optional<UserWorkout> userWorkout = userWorkoutRepository.findById(userWorkoutId);
        if (userWorkout.isPresent()) {
            userWorkout.get().setCompleted(true);
            return userWorkoutRepository.save(userWorkout.get());
        }
        throw new RuntimeException("Workout not found");
    }
}