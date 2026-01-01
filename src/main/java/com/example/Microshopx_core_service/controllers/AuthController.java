package com.example.Microshopx_core_service.controllers;

import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.service.AuthService;
import com.example.Microshopx_core_service.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/user/register")
    public ResponseEntity<SuccessResponse<UserRegisterResponse>> register(@RequestBody UserRegisterRequest request) {
        UserRegisterResponse result = authService.registerUser(request);
        return ResponseEntity.ok(new SuccessResponse<>(201, "User registered successfully", result));
    }

    @PostMapping("/user/login")
    public ResponseEntity<SuccessResponse<LoginResponse>> login(
            @RequestBody LoginRequest request,
            HttpServletResponse response) {
        LoginResponse result = authService.login(request);

        // Set JWT token in HTTP-only cookie
        Cookie cookie = new Cookie("token", result.getToken());
        cookie.setHttpOnly(true);
        cookie.setSecure(false); // Set to true in production with HTTPS
        cookie.setPath("/");
        cookie.setMaxAge((int) (jwtService.getJwtExpiration() / 1000)); // Convert ms to seconds
        response.addCookie(cookie);

        return ResponseEntity.ok(new SuccessResponse<>(200, "Login successful", result));
    }

    @PostMapping("/user/logout")
    public ResponseEntity<SuccessResponse<String>> logout(HttpServletResponse response) {
        // Clear the token cookie
        Cookie cookie = new Cookie("token", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0); // Expire immediately
        response.addCookie(cookie);

        return ResponseEntity.ok(new SuccessResponse<>(200, "Logout successful", "User logged out"));
    }
}
