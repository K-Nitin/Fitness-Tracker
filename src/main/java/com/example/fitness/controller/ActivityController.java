package com.example.fitness.controller;

import com.example.fitness.entity.ActivityLog;
import com.example.fitness.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {
    @Autowired
    private ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityLog> logActivity(@RequestBody ActivityLog activity) {
        return ResponseEntity.ok(activityService.logActivity(activity));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ActivityLog>> getUserActivities(@PathVariable Integer userId) {
        return ResponseEntity.ok(activityService.getUserActivities(userId));
    }

    @GetMapping("/user/{userId}/range")
    public ResponseEntity<List<ActivityLog>> getUserActivitiesByDateRange(@PathVariable Integer userId,
                                                                         @RequestParam String startDate,
                                                                         @RequestParam String endDate) {
        return ResponseEntity.ok(activityService.getUserActivitiesByDateRange(userId, 
                LocalDate.parse(startDate), LocalDate.parse(endDate)));
    }

    @GetMapping("/user/{userId}/calories")
    public ResponseEntity<Double> getTotalCaloriesBurned(@PathVariable Integer userId) {
        return ResponseEntity.ok(activityService.getTotalCaloriesBurned(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActivityLog> updateActivity(@PathVariable Integer id, @RequestBody ActivityLog activity) {
        activity.setActivityId(id);
        return ResponseEntity.ok(activityService.updateActivity(activity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActivity(@PathVariable Integer id) {
        activityService.deleteActivity(id);
        return ResponseEntity.ok().build();
    }
}