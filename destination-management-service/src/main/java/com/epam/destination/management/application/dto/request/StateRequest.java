package com.epam.destination.management.application.dto.request;



import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StateRequest {
    private Long stateId;
    private String stateName;
    private String imageUrl;
    private CountryRequest country;
}
