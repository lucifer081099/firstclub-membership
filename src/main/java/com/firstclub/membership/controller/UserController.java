package com.firstclub.membership.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.firstclub.membership.dto.ApiResponse;
import com.firstclub.membership.model.UserProfile;
import com.firstclub.membership.repo.UserProfileRepository;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserProfileRepository userRepository;

    public UserController(UserProfileRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create user
    @PostMapping
    public ApiResponse<UserProfile> createUser(@RequestBody UserProfile user) {
        UserProfile saved = userRepository.save(user);
        return ApiResponse.ok("User created successfully", saved);
    }

    // Get single user
    @GetMapping("/{userId}")
    public ResponseEntity<?> getUser(@PathVariable("userId") Long userId) {
        return userRepository.findById(userId)
            .<ResponseEntity<?>>map(u -> ResponseEntity.ok(ApiResponse.ok("User found", u)))
            .orElse(ResponseEntity.ok(ApiResponse.ok("User not found", null)));
    }

    // Get all users
    @GetMapping
    public ApiResponse<List<UserProfile>> listUsers() {
        List<UserProfile> users = userRepository.findAll();
        return ApiResponse.ok("All users fetched", users);
    }
}
