package com.pablo.events.domain.ports.in.auth;

import com.pablo.events.domain.model.User;

public interface RegisterUseCase {
    User register(User user);
}
