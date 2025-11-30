package com.pablo.events.application.usecase.event;

import com.pablo.events.domain.model.Event;
import com.pablo.events.domain.ports.in.event.GetAllEventsUseCase;
import com.pablo.events.domain.ports.out.EventRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class GetAllEventsUseCaseImpl implements GetAllEventsUseCase {

    private final EventRepositoryPort repository;

    @Override
    @Transactional(readOnly = true)
    public Page<Event> handle(String city, LocalDate date, Pageable pageable) {
        // Tratamos `date` como dateFrom (>= date). dateTo, venueId y category quedan null por ahora.
        return repository.findAllByFilters(city, date, null, null, null, pageable);
    }
}
