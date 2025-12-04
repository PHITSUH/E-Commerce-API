package com.example.demo.service;

import com.example.demo.dto.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<String> registerUser(User user) {
        if(user.getUsername() == null || user.getPassword() == null
                || user.getEmail() == null || user.getRole() == null
                || user.getPhone() == null || user.getPassword().isEmpty()
                || user.getUsername().isEmpty() || user.getRole().isEmpty()
                || user.getEmail().isEmpty() || user.getPhone().isEmpty()) {
            return ResponseEntity.badRequest().body("Fields cannot be empty");
        }

        if(userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("User Registered Successfully");
    }
}
