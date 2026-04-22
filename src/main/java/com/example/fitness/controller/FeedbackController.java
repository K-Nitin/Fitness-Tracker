package com.example.fitness.controller;

import com.example.fitness.entity.TrainerFeedback;
import com.example.fitness.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<TrainerFeedback> createFeedback(@RequestParam Integer trainerId,
                                                         @RequestParam Integer userId,
                                                         @RequestParam(required = false) Integer reportId,
                                                         @RequestParam String feedbackText) {
        return ResponseEntity.ok(feedbackService.createFeedback(trainerId, userId, reportId, feedbackText));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TrainerFeedback>> getFeedbackForUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(feedbackService.getFeedbackForUser(userId));
    }

    @GetMapping("/trainer/{trainerId}")
    public ResponseEntity<List<TrainerFeedback>> getFeedbackByTrainer(@PathVariable Integer trainerId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByTrainer(trainerId));
    }

    @GetMapping("/report/{reportId}")
    public ResponseEntity<List<TrainerFeedback>> getFeedbackForReport(@PathVariable Integer reportId) {
        return ResponseEntity.ok(feedbackService.getFeedbackForReport(reportId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerFeedback> getFeedbackById(@PathVariable Integer id) {
        return feedbackService.getFeedbackById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerFeedback> updateFeedback(@PathVariable Integer id, @RequestBody TrainerFeedback feedback) {
        feedback.setFeedbackId(id);
        return ResponseEntity.ok(feedbackService.updateFeedback(feedback));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Integer id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.ok().build();
    }
}