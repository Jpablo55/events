package com.pablo.events.domain.ports.out;

import com.pablo.events.domain.model.User;

import java.util.Optional;

public interface UserRepositoryPort {
    User save(User u);
    Optional<User> findByUsername(String username);
    Optional<User> findById(Long id);
    boolean existsByUsername(String username);
}
