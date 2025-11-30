package com.pablo.events.infrastructure.adapters.out.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "events", uniqueConstraints = {@UniqueConstraint(columnNames = {"name"})})
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private LocalDate date;

    // Join column nombrado "id_venue" para coincidir con las migraciones/DDL
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venue_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private VenueEntity venue;

    @Column
    private String category;

    @Column
    private String city;

    @Column(length = 1000)
    private String description;
}
