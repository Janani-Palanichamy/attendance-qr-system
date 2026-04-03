package com.example.attendancedesignathon.service;

import com.example.attendancedesignathon.model.User;
import com.example.attendancedesignathon.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register user
    public String register(User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            return "User already exists";
        }

        userRepository.save(user);
        return "User registered successfully";
    }

    // Login user
    public String login(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            return "User not found";
        }

        if (!user.get().getPassword().equals(password)) {
            return "Invalid password";
        }

        return "Login successful";
    }
}