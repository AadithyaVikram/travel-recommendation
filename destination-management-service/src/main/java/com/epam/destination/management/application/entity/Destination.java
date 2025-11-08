package com.epam.destination.management.application.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "destinations")
@Builder
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "destination_id")
    private Long destinationId;

    @Column(nullable = false, name = "destination_name", unique = true)
    private String destinationName;

    @Column(nullable = false, name = "description")
    private String description;

    @Column(nullable = false, name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    @Column(nullable = false, name = "rating")
    private Double rating;

    @ManyToOne
    @JoinColumn(name = "state_id", nullable = false)
    private State state;
}
