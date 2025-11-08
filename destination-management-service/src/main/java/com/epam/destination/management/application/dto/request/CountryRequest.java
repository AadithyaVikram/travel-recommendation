package com.epam.destination.management.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountryRequest {
    private Long countryId;
    private String countryName;
    private String imageUrl;
}
