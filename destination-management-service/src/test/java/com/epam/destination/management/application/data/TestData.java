package com.epam.destination.management.application.data;

import com.epam.destination.management.application.dto.request.DestinationRequest;
import com.epam.destination.management.application.dto.response.DestinationResponse;
import com.epam.destination.management.application.dto.request.StateRequest;
import com.epam.destination.management.application.entity.Destination;

public class TestData {

    public static DestinationRequest getDestinationRequest(){
        return DestinationRequest.builder()
                .destinationName("Test Destination")
                .description("Test Description")
                .imageUrl("http://example.com/image.jpg")
                .rating(4.5)
                .state(new StateRequest()) // Add appropriate initialization if needed
                .build();
    }

    public static Destination getDestination1(){
        return Destination.builder()
                .destinationId(1L)
                .destinationName("Destination 1")
                .description("Description 1")
                .imageUrl("http://example.com/image1.jpg")
                .rating(4.0)
                .build();
    }

    public static Destination getDestination2(){
        return Destination.builder()
                .destinationId(2L)
                .destinationName("Destination 2")
                .description("Description 2")
                .imageUrl("http://example.com/image2.jpg")
                .rating(3.5)
                .build();
    }

    public static DestinationResponse getDestinationResponse1(){
        return DestinationResponse.builder()
                .destinationName("Destination 1")
                .description("Description 1")
                .imageUrl("http://example.com/image1.jpg")
                .rating(4.0)
                .build();
    }

    public static DestinationResponse getDestinationResponse2(){
        return DestinationResponse.builder()
                .destinationName("Destination 2")
                .description("Description 2")
                .imageUrl("http://example.com/image2.jpg")
                .rating(3.5)
                .build();
    }

}
