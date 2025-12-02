package com.pablo.events.domain.ports.in.auth;

import com.pablo.events.domain.model.User;

public interface LoginUseCase {
    /**
     * Returns a JWT token (string) when credentials are valid.
     */
    String login(String username, String rawPassword);
}
