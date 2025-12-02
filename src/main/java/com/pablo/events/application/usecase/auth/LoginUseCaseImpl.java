package com.pablo.events.application.usecase.auth;

import com.pablo.events.domain.exception.UnauthorizedException;
import com.pablo.events.domain.model.User;
import com.pablo.events.domain.ports.in.auth.LoginUseCase;
import com.pablo.events.domain.ports.out.UserRepositoryPort;
import com.pablo.events.infrastructure.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LoginUseCaseImpl implements LoginUseCase {

    private final UserRepositoryPort userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Override
    @Transactional(readOnly = true)
    public String login(String username, String rawPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("invalid credentials"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new UnauthorizedException("invalid credentials");
        }
        return jwtProvider.generateToken(user.getUsername(), user.getRoles());
    }
}