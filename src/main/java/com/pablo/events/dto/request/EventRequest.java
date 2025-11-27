package com.pablo.events.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventRequest {
    @NotBlank(message = "The event name is required")
    private String name;

    @NotNull(message = "The date is mandatory")
    private LocalDate date;

    @NotNull(message = "Venue ID is required")
    private Long idVenue;

    private String category;
    private String city;
    private String description;
}
