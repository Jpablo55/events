package com.pablo.events.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {
    @NotBlank(message = "The event name is required")
    private String name;

    @NotBlank(message = "City is required")
    private String city;

    private String category;

    @NotBlank(message = "Start date is required")
    private String startDate;

    private String description;
}
