package com.example.fitness.repository;

import com.example.fitness.entity.TrainerFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainerFeedbackRepository extends JpaRepository<TrainerFeedback, Integer> {
    List<TrainerFeedback> findByUserId(Integer userId);
    List<TrainerFeedback> findByTrainerId(Integer trainerId);
    List<TrainerFeedback> findByReportId(Integer reportId);
}