package com.pablo.events.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VenueRequest {
    @NotBlank(message = "The venue name is required")
    private String name;

    @NotBlank(message = "Location is mandatory")
    private String location;
}
