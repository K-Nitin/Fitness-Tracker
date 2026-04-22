package com.example.fitness.controller;

import com.example.fitness.entity.Workout;
import com.example.fitness.entity.UserWorkout;
import com.example.fitness.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {
    @Autowired
    private WorkoutService workoutService;

    @PostMapping
    public ResponseEntity<Workout> createWorkout(@RequestBody Workout workout) {
        return ResponseEntity.ok(workoutService.createWorkout(workout));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Workout> getWorkoutById(@PathVariable Integer id) {
        return workoutService.getWorkoutById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/creator/{createdBy}")
    public ResponseEntity<List<Workout>> getWorkoutsByCreator(@PathVariable Integer createdBy) {
        return ResponseEntity.ok(workoutService.getWorkoutsByCreator(createdBy));
    }

    @PostMapping("/schedule")
    public ResponseEntity<UserWorkout> scheduleWorkout(@RequestParam Integer userId, 
                                                      @RequestParam Integer workoutId, 
                                                      @RequestParam String date) {
        return ResponseEntity.ok(workoutService.scheduleWorkout(userId, workoutId, LocalDate.parse(date)));
    }

    @GetMapping("/schedule/{userId}")
    public ResponseEntity<List<UserWorkout>> getUserSchedule(@PathVariable Integer userId) {
        return ResponseEntity.ok(workoutService.getUserSchedule(userId));
    }

    @PutMapping("/complete/{userWorkoutId}")
    public ResponseEntity<UserWorkout> completeWorkout(@PathVariable Integer userWorkoutId) {
        return ResponseEntity.ok(workoutService.completeWorkout(userWorkoutId));
    }
}