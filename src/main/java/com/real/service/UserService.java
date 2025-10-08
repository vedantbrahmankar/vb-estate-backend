package com.real.service;

import com.real.model.User;

import com.real.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    // Constructor Injection
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

 
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
