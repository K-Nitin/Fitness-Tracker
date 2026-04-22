package com.example.fitness.service;

import com.example.fitness.entity.User;
import com.example.fitness.entity.LoginActivity;
import com.example.fitness.repository.LoginActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UserService userService;
    
    @Autowired
    private LoginActivityRepository loginActivityRepository;

    public Optional<User> login(String email, String password) {
        Optional<User> user = userService.getUserByEmail(email);
        if (user.isPresent() && validatePassword(password, user.get().getPasswordHash())) {
            logLoginActivity(user.get().getUserId(), null, null);
            return user;
        }
        return Optional.empty();
    }

    public User register(User user) {
        if (userService.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        user.setPasswordHash(hashPassword(user.getPasswordHash()));
        return userService.createUser(user);
    }

    private void logLoginActivity(Integer userId, String ipAddress, String deviceInfo) {
        LoginActivity activity = new LoginActivity();
        activity.setUserId(userId);
        activity.setIpAddress(ipAddress);
        activity.setDeviceInfo(deviceInfo);
        activity.setLoginTime(LocalDateTime.now());
        loginActivityRepository.save(activity);
    }

    private boolean validatePassword(String password, String hash) {
        return hashPassword(password).equals(hash);
    }

    private String hashPassword(String password) {
        return password; // Implement proper hashing
    }
}