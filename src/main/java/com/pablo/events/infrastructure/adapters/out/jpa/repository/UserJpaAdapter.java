package com.pablo.events.infrastructure.adapters.out.jpa;

import com.pablo.events.domain.model.User;
import com.pablo.events.domain.ports.out.UserRepositoryPort;
import com.pablo.events.infrastructure.adapters.mapper.UserEntityMapper;
import com.pablo.events.infrastructure.adapters.out.jpa.entity.UserEntity;
import com.pablo.events.infrastructure.adapters.out.jpa.repository.DataUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserJpaAdapter implements UserRepositoryPort {

    private final DataUserRepository jpa;
    private final UserEntityMapper mapper;

    @Override
    public User save(User u) {
        UserEntity entity = mapper.toEntity(u);
        // if domain.password is hashed already, ensure it's used; mapper keeps password if present.
        // (If mapper ignored password, handle here)
        if (u.getPassword() != null) entity.setPassword(u.getPassword());
        UserEntity saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpa.findByUsername(username).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpa.existsByUsername(username);
    }
}
