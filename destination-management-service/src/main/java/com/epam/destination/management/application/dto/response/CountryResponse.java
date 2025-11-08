package com.epam.destination.management.application.dto.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CountryResponse {
    private Long countryId;
    private String countryName;
    private String imageUrl;
}