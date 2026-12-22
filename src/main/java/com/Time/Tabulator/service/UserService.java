package com.Time.Tabulator.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Time.Tabulator.entity.User;
import com.Time.Tabulator.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public User signup(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        String role = user.getRole();

        if (role == null || role.isBlank()) {
            throw new RuntimeException("Please select a role");
        }

        role = role.trim().toUpperCase();

        switch (role) {
            case "STUDENT":
            case "CC":
            case "DR":
            case "FACULTY":
            case "HR":
            case "TIMETABLE":
            case "TIMETABLE COMMITTEE":
            case "HOD":
            case "COORDINATOR":
                break;
            default:
                throw new RuntimeException("Invalid role: " + user.getRole());
        }

        user.setRole(role);
        User savedUser = userRepository.save(user);

        savedUser.setPassword(null);
        return savedUser;
    }

    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        user.setPassword(null);
        return user;
    }
}