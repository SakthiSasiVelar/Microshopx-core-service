package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.Entity.User;
import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.exception.EmailAlreadyTakenException;
import com.example.Microshopx_core_service.exception.InvalidEmailPasswordException;
import com.example.Microshopx_core_service.model.CustomUserDetails;
import com.example.Microshopx_core_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public UserRegisterResponse registerUser(UserRegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyTakenException("Email already registered: " + request.getEmail());
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("User") // Default role
                .build();

        User savedUser = userRepository.save(user);

        return UserRegisterResponse.builder()
                .userId(savedUser.getId())
                .userName(savedUser.getName())
                .email(savedUser.getEmail())
                .build();
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidEmailPasswordException());

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidEmailPasswordException();
        }

        CustomUserDetails userDetails = CustomUserDetails.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .password(user.getPassword())
                .role(user.getRole())
                .build();

        String token = jwtService.generateToken(userDetails);

        return LoginResponse.builder()
                .email(user.getEmail())
                .userId(user.getId())
                .token(token)
                .role(user.getRole())
                .name(user.getName())
                .build();
    }

    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        return UserResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
