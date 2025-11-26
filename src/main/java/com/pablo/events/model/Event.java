package com.pablo.events.model;

public class Event {
    private Long id;
    private String name;
    private String city;
    private String category;
    private String startDate;
    private String description;

    public Event() {}

    public Event(Long id, String name, String city, String category, String startDate, String description) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.category = category;
        this.startDate = startDate;
        this.description = description;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

