package com.pablo.events.domain.model;

import java.time.LocalDate;

public class Event {
    private Long id;
    private String name;
    private LocalDate date;
    private Long idVenue;
    private String category;
    private String city;
    private String description;

    public Event() {}

    public Event(Long id, String name, LocalDate date, Long idVenue, String category, String city, String description) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.idVenue = idVenue;
        this.category = category;
        this.city = city;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getIdVenue() { return idVenue; }
    public void setIdVenue(Long idVenue) { this.idVenue = idVenue; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
