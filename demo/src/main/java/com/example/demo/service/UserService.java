package com.example.demo.service;

import com.example.demo.dto.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<String> updateUser(User user) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Optional<User> oldUser = userRepository.findByUsername(auth.getName());
        if(oldUser.isPresent()) {
            if(user.getUsername() != null) {
                oldUser.get().setUsername(user.getUsername());
            }
            if(user.getPassword() != null) {
                oldUser.get().setPassword(passwordEncoder.encode(user.getPassword()));
            }
            if(user.getEmail() != null) {
                oldUser.get().setEmail(user.getEmail());
            }
            if(user.getPhone() != null) {
                oldUser.get().setPhone(user.getPhone());
            }
        }
        userRepository.save(oldUser.get());
        return ResponseEntity.ok("User updated successfully");
    }
}
