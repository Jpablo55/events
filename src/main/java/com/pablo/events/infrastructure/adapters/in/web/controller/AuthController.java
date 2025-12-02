package com.pablo.events.infrastructure.adapters.in.web.controller;

import com.pablo.events.domain.model.User;
import com.pablo.events.domain.ports.in.auth.LoginUseCase;
import com.pablo.events.domain.ports.in.auth.RegisterUseCase;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.LoginRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.request.RegisterRequest;
import com.pablo.events.infrastructure.adapters.in.web.dto.response.AuthResponse;
import com.pablo.events.infrastructure.adapters.mapper.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RegisterUseCase registerUseCase;
    private final LoginUseCase loginUseCase;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        User domain = userMapper.toDomain(request);
        User created = registerUseCase.register(domain);
        String token = loginUseCase.login(created.getUsername(), // login returns token
                // we must use raw password - but after register password is hashed,
                // common approach: generate token directly here via JwtProvider.
                // Simpler: call registerUseCase then build response without token,
                // but to keep flow, generate token using loginUseCase with provided raw password.
                request.getPassword()
        );
        return ResponseEntity.ok(new AuthResponse(token, created.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        String token = loginUseCase.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(new AuthResponse(token, request.getUsername()));
    }
}
