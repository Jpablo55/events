package com.pablo.events.application.usecase.auth;

import com.pablo.events.domain.exception.BadRequestException;
import com.pablo.events.domain.model.User;
import com.pablo.events.domain.ports.in.auth.RegisterUseCase;
import com.pablo.events.domain.ports.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RegisterUseCaseImpl implements RegisterUseCase {

    private final UserRepositoryPort userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User register(User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new BadRequestException("username required");
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new BadRequestException("username already exists");
        }
        // encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(Set.of("ROLE_USER"));
        }
        return userRepository.save(user);
    }
}
