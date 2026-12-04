package com.auth.demo.Services;

import com.auth.demo.model.UserData;
import com.auth.demo.Repository.UserRepository;
import com.auth.demo.dto.SignInRequest;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean register(SignInRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            return false;
        }

        UserData user = new UserData();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return true;
    }

    public boolean login(SignInRequest request) {

        // Find user using username
        UserData user = userRepository
                .findByUsername(request.getUsername())
                .orElse(null);

        // Check whether user exists
        if (user == null) {
            return false;
        }

        // Compare entered password with stored BCrypt hash
        return passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );
    }
}