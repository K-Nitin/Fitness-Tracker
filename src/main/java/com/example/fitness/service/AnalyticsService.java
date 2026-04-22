package com.example.fitness.service;

import com.example.fitness.entity.ProgressReport;
import com.example.fitness.entity.ActivityLog;
import com.example.fitness.repository.ProgressReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AnalyticsService {
    @Autowired
    private ProgressReportRepository progressReportRepository;
    
    @Autowired
    private ActivityService activityService;

    public ProgressReport generateProgressReport(Integer userId, LocalDate reportDate) {
        List<ActivityLog> activities = activityService.getUserActivitiesByDateRange(
            userId, reportDate.minusDays(30), reportDate);
        
        ProgressReport report = new ProgressReport();
        report.setUserId(userId);
        report.setReportDate(reportDate);
        report.setTotalWorkouts(activities.size());
        report.setTotalDuration(activities.stream().mapToInt(a -> a.getDurationMinutes() != null ? a.getDurationMinutes() : 0).sum());
        report.setTotalCalories(activities.stream().mapToDouble(a -> a.getCaloriesBurned() != null ? a.getCaloriesBurned() : 0.0).sum());
        
        return progressReportRepository.save(report);
    }

    public List<ProgressReport> getUserReports(Integer userId) {
        return progressReportRepository.findByUserIdOrderByReportDateDesc(userId);
    }

    public Optional<ProgressReport> getReportByDate(Integer userId, LocalDate date) {
        return progressReportRepository.findByUserIdAndReportDate(userId, date);
    }

    public ProgressReport updateReport(ProgressReport report) {
        return progressReportRepository.save(report);
    }
}