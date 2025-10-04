package com.springboot.intermediate.controller;

import com.springboot.intermediate.dto.AuthDto;
import com.springboot.intermediate.entity.User;
import com.springboot.intermediate.exception.ResourceNotFoundException;
import com.springboot.intermediate.repository.UserRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication controller demonstrating:
 * - JWT authentication
 * - Input validation with @Valid
 * - Exception handling
 * - API versioning
 */
@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder encoder;

    /**
     * Authenticate user and return JWT token
     * Demonstrates: JWT authentication, validation, custom error handling
     */
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody AuthDto.LoginRequest loginRequest) {
        logger.info("Authentication attempt for user: {}", loginRequest.getUsername());

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

            User user = userRepository.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("User", "username", loginRequest.getUsername()));

            // In a real application, generate JWT token here
            String jwt = "mock-jwt-token-for-" + user.getUsername();

            logger.info("User {} authenticated successfully", user.getUsername());

            return ResponseEntity.ok(new AuthDto.JwtResponse(jwt, user.getUsername(), user.getEmail(), user.getRole().name()));
        } catch (Exception e) {
            logger.error("Authentication failed for user: {}", loginRequest.getUsername(), e);
            throw e;
        }
    }

    /**
     * Register new user
     * Demonstrates: Input validation, business logic validation, conflict handling
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody AuthDto.RegisterRequest registerRequest) {
        logger.info("Registration attempt for user: {}", registerRequest.getUsername());

        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            logger.warn("Registration failed: Username {} already exists", registerRequest.getUsername());
            throw new IllegalArgumentException("Username is already taken!");
        }

        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            logger.warn("Registration failed: Email {} already exists", registerRequest.getEmail());
            throw new IllegalArgumentException("Email is already in use!");
        }

        // Create new user account
        User user = new User(registerRequest.getUsername(),
                registerRequest.getEmail(),
                encoder.encode(registerRequest.getPassword()),
                registerRequest.getFirstName(),
                registerRequest.getLastName(),
                com.springboot.intermediate.entity.Role.USER);

        userRepository.save(user);
        logger.info("User {} registered successfully", user.getUsername());

        return ResponseEntity.ok().body("User registered successfully!");
    }

    /**
     * Get current user info
     * Demonstrates: Security context, user details
     */
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        if (authentication == null) {
            throw new ResourceNotFoundException("User", "authentication", "null");
        }

        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        logger.info("User info requested for: {}", username);
        return ResponseEntity.ok(user);
    }
}