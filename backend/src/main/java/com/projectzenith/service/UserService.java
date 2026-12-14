package com.projectzenith.service;

import com.projectzenith.dto.RegisterRequest;
import com.projectzenith.entity.User;
import com.projectzenith.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // --- REGISTER METHOD ---
    public User register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setAge(request.getAge());
        user.setSport(request.getSport());
        user.setRole(request.getRole()); 
        user.setPosition(request.getPosition());
        user.setGender(request.getGender()); // New Gender Logic

        return userRepository.save(user);
    }

    // --- LOGIN METHOD ---
    public User login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
}