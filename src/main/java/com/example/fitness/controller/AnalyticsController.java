package com.example.fitness.controller;

import com.example.fitness.entity.ProgressReport;
import com.example.fitness.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
    @Autowired
    private AnalyticsService analyticsService;

    @PostMapping("/report/{userId}")
    public ResponseEntity<ProgressReport> generateProgressReport(@PathVariable Integer userId,
                                                               @RequestParam String reportDate) {
        return ResponseEntity.ok(analyticsService.generateProgressReport(userId, LocalDate.parse(reportDate)));
    }

    @GetMapping("/reports/{userId}")
    public ResponseEntity<List<ProgressReport>> getUserReports(@PathVariable Integer userId) {
        return ResponseEntity.ok(analyticsService.getUserReports(userId));
    }

    @GetMapping("/report/{userId}/{date}")
    public ResponseEntity<ProgressReport> getReportByDate(@PathVariable Integer userId, @PathVariable String date) {
        return analyticsService.getReportByDate(userId, LocalDate.parse(date))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/report/{id}")
    public ResponseEntity<ProgressReport> updateReport(@PathVariable Integer id, @RequestBody ProgressReport report) {
        report.setReportId(id);
        return ResponseEntity.ok(analyticsService.updateReport(report));
    }
}