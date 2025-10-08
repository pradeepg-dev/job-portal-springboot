package com.pradeep.service;


import com.pradeep.entity.User;
import com.pradeep.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder; // For encrypting passwords

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new user
    public User registerUser(User user) {
        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // Find user by email (used in login)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Optional: find user by id
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
}

