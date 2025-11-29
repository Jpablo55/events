package com.pablo.events.application.usecase.event;

import com.pablo.events.domain.model.Event;
import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.ports.in.event.GetEventUseCase;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetEventUseCaseImpl implements GetEventUseCase {

    private final EventRepositoryPort repository;

    @Override
    @Transactional(readOnly = true)
    public Event getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));
    }
}
