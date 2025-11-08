package com.epam.destination.management.application.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DestinationResponse {
    private Long destinationId;
    private String destinationName;
    private String imageUrl;
    private String description;
    private Double rating;
    @JsonIgnore
    private StateResponse state;
}