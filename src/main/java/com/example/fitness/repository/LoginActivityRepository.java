package com.example.fitness.repository;

import com.example.fitness.entity.LoginActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LoginActivityRepository extends JpaRepository<LoginActivity, Integer> {
    List<LoginActivity> findByUserIdOrderByLoginTimeDesc(Integer userId);
}