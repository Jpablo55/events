package com.pablo.events.application.usecase.event;

import com.pablo.events.domain.exception.ResourceNotFoundException;
import com.pablo.events.domain.ports.in.event.DeleteEventUseCase;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteEventUseCaseImpl implements DeleteEventUseCase {

    private final EventRepositoryPort eventRepository;

    @Override
    @Transactional
    public void delete(Long id) {
        if (eventRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Event not found with ID: " + id);
        }
        eventRepository.deleteById(id);
    }
}
