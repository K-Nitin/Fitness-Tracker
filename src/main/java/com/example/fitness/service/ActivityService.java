package com.example.fitness.service;

import com.example.fitness.entity.ActivityLog;
import com.example.fitness.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ActivityService {
    @Autowired
    private ActivityLogRepository activityLogRepository;

    public ActivityLog logActivity(ActivityLog activity) {
        return activityLogRepository.save(activity);
    }

    public List<ActivityLog> getUserActivities(Integer userId) {
        return activityLogRepository.findByUserId(userId);
    }

    public List<ActivityLog> getUserActivitiesByDateRange(Integer userId, LocalDate startDate, LocalDate endDate) {
        return activityLogRepository.findByUserIdAndActivityDateBetween(userId, startDate, endDate);
    }

    public Double getTotalCaloriesBurned(Integer userId) {
        Double total = activityLogRepository.getTotalCaloriesByUserId(userId);
        return total != null ? total : 0.0;
    }

    public ActivityLog updateActivity(ActivityLog activity) {
        return activityLogRepository.save(activity);
    }

    public void deleteActivity(Integer activityId) {
        activityLogRepository.deleteById(activityId);
    }
}