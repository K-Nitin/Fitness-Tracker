package com.example.fitness.service;

import com.example.fitness.entity.TrainerFeedback;
import com.example.fitness.repository.TrainerFeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {
    @Autowired
    private TrainerFeedbackRepository feedbackRepository;

    public TrainerFeedback createFeedback(Integer trainerId, Integer userId, Integer reportId, String feedbackText) {
        TrainerFeedback feedback = new TrainerFeedback();
        feedback.setTrainerId(trainerId);
        feedback.setUserId(userId);
        feedback.setReportId(reportId);
        feedback.setFeedbackText(feedbackText);
        feedback.setFeedbackDate(LocalDateTime.now());
        return feedbackRepository.save(feedback);
    }

    public List<TrainerFeedback> getFeedbackForUser(Integer userId) {
        return feedbackRepository.findByUserId(userId);
    }

    public List<TrainerFeedback> getFeedbackByTrainer(Integer trainerId) {
        return feedbackRepository.findByTrainerId(trainerId);
    }

    public List<TrainerFeedback> getFeedbackForReport(Integer reportId) {
        return feedbackRepository.findByReportId(reportId);
    }

    public Optional<TrainerFeedback> getFeedbackById(Integer feedbackId) {
        return feedbackRepository.findById(feedbackId);
    }

    public TrainerFeedback updateFeedback(TrainerFeedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public void deleteFeedback(Integer feedbackId) {
        feedbackRepository.deleteById(feedbackId);
    }
}