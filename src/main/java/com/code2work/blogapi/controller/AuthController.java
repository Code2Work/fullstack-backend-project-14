package com.code2work.blogapi.controller;

import com.code2work.blogapi.dto.RegisterRequest;
import com.code2work.blogapi.dto.UserResponse;
import com.code2work.blogapi.entity.User;
import com.code2work.blogapi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/** Kayıt controller'ı — /register herkese açık. */
@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        // TODO 10: authService.register(request) → new UserResponse(id, username, role) → 201 dön.
        return ResponseEntity.status(HttpStatus.CREATED).body(null); // TODO
    }
}
