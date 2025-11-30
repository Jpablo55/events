package com.pablo.events.domain.model;

public class Venue {
    private Long id;
    private String name;
    private String city;

    public Venue() {}

    public Venue(Long id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    // id
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // name
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // canonical: city
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

}
