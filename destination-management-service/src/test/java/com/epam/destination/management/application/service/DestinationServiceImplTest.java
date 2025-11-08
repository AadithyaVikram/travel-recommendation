package com.epam.destination.management.application.service;

import com.epam.destination.management.application.data.TestData;
import com.epam.destination.management.application.dto.request.DestinationRequest;
import com.epam.destination.management.application.dto.response.DestinationResponse;
import com.epam.destination.management.application.entity.Destination;
import com.epam.destination.management.application.exception.DestinationException;
import com.epam.destination.management.application.repository.DestinationRepository;
import com.epam.destination.management.application.dto.response.Response;
import com.epam.destination.management.application.service.impl.DestinationServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DestinationServiceImplTest extends TestData {

    @Mock
    private DestinationRepository destinationRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private DestinationServiceImpl destinationService;

    @Test
    public void testCreateDestination() {
        DestinationRequest request = getDestinationRequest();
        Destination destination = getDestination1();
        DestinationResponse destinationResponse = getDestinationResponse1();

        // Stubbing behavior
        when(objectMapper.convertValue(any(DestinationRequest.class), eq(Destination.class))).thenReturn(destination);
        when(destinationRepository.save(any(Destination.class))).thenReturn(destination);
        when(objectMapper.convertValue(any(Destination.class), eq(DestinationResponse.class))).thenReturn(destinationResponse);

        // Invoking the method under test
        Response response = destinationService.createDestination(request);

        // Verifying the outcome
        assertEquals(HttpStatus.CREATED, response.getStatus());
        assertEquals(destinationResponse, response.getData());

        // Verifying interactions with matchers
        verify(destinationRepository, times(1)).save(any(Destination.class));
        verify(objectMapper, times(1)).convertValue(any(DestinationRequest.class), eq(Destination.class));
        verify(objectMapper, times(1)).convertValue(any(Destination.class), eq(DestinationResponse.class));
    }


    @Test
    public void testGetDestinationNamesByStateId() {
        Long stateId = 1L;
        int page = 0;
        int size = 10;

        Destination destination1 = getDestination1();
        Destination destination2 =getDestination2();
        DestinationResponse destinationResponse1 = getDestinationResponse1();
        DestinationResponse destinationResponse2 = getDestinationResponse2();

        List<Destination> destinations = Arrays.asList(destination1, destination2);
        Page<Destination> destinationPage = new PageImpl<>(destinations, PageRequest.of(page, size), destinations.size());

        when(destinationRepository.findByStateStateId(stateId, PageRequest.of(page, size))).thenReturn(destinationPage);
        when(objectMapper.convertValue(destination1, DestinationResponse.class)).thenReturn(destinationResponse1);
        when(objectMapper.convertValue(destination2, DestinationResponse.class)).thenReturn(destinationResponse2);

        // Act
        Response response = destinationService.getDestinationNamesByStateId(stateId, page, size);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("Destinations successfully retrieved", response.getMessage());

        // Extract the list from the Page object and assert its content
        List<DestinationResponse> data = (List<DestinationResponse>) ((Page<?>) response.getData()).getContent();
        assertEquals(2, data.size());
        assertEquals(destinationResponse1, data.get(0));
        assertEquals(destinationResponse2, data.get(1));

        verify(destinationRepository, times(1)).findByStateStateId(stateId, PageRequest.of(page, size));
        verify(objectMapper, times(1)).convertValue(destination1, DestinationResponse.class);
        verify(objectMapper, times(1)).convertValue(destination2, DestinationResponse.class);
    }

    @Test
    public void testGetDestinationNamesByStateId_NoDestinationsFound() {
        Long stateId = 1L;
        int page = 0;
        int size = 10;

        Page<Destination> emptyPage = new PageImpl<>(List.of(), PageRequest.of(page, size), 0);

        when(destinationRepository.findByStateStateId(stateId, PageRequest.of(page, size))).thenReturn(emptyPage);

        DestinationException thrownException = assertThrows(
                DestinationException.class,
                () -> destinationService.getDestinationNamesByStateId(stateId, page, size)
        );

        assertEquals("Destinations not found for state id : " + stateId, thrownException.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, thrownException.getStatus());
        verify(destinationRepository, times(1)).findByStateStateId(stateId, PageRequest.of(page, size));
    }

    @Test
    public void testDeleteDestinationById_Success() {
        Long destinationId = 1L;
        Destination destination = getDestination1();

        when(destinationRepository.findById(destinationId)).thenReturn(java.util.Optional.of(destination));

        Response response = destinationService.deleteDestinationById(destinationId);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("Destination with ID " + destinationId + " has been successfully deleted.", response.getMessage());
        verify(destinationRepository, times(1)).findById(destinationId);
        verify(destinationRepository, times(1)).delete(destination);
    }

    @Test
    public void testDeleteDestinationById_NotFound() {
        Long destinationId = 1L;

        when(destinationRepository.findById(destinationId)).thenReturn(java.util.Optional.empty());

        DestinationException thrownException = assertThrows(
                DestinationException.class,
                () -> destinationService.deleteDestinationById(destinationId)
        );

        assertEquals("Destination not found with id: " + destinationId, thrownException.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, thrownException.getStatus());
        verify(destinationRepository, times(1)).findById(destinationId);
        verify(destinationRepository, never()).delete(any());
    }

    @Test
    public void testUpdateDestination_Success() {
        Long destinationId = 1L;
        DestinationRequest request = getDestinationRequest();

        Destination existingDestination = Destination.builder()
                .destinationId(destinationId)
                .destinationName("Old Destination")
                .description("Old Description")
                .imageUrl("http://example.com/old-image.jpg")
                .rating(3.5)
                .build();

        Destination updatedDestination = Destination.builder()
                .destinationId(destinationId)
                .destinationName("Updated Destination")
                .description("Updated Description")
                .imageUrl("http://example.com/updated-image.jpg")
                .rating(5.0)
                .build();

        DestinationResponse destinationResponse = DestinationResponse.builder()
                .destinationName("Updated Destination")
                .description("Updated Description")
                .imageUrl("http://example.com/updated-image.jpg")
                .rating(5.0)
                .build();

        when(destinationRepository.findById(destinationId)).thenReturn(java.util.Optional.of(existingDestination));
        when(objectMapper.convertValue(request, Destination.class)).thenReturn(updatedDestination);
        when(destinationRepository.save(updatedDestination)).thenReturn(updatedDestination);
        when(objectMapper.convertValue(updatedDestination, DestinationResponse.class)).thenReturn(destinationResponse);

        Response response = destinationService.updateDestination(destinationId, request);

        assertEquals(HttpStatus.OK, response.getStatus());
        assertEquals("Destination updated successfully.", response.getMessage());
        assertEquals(destinationResponse, response.getData());

        verify(destinationRepository, times(1)).findById(destinationId);
        verify(destinationRepository, times(1)).save(updatedDestination);
        verify(objectMapper, times(1)).convertValue(request, Destination.class);
        verify(objectMapper, times(1)).convertValue(updatedDestination, DestinationResponse.class);
    }

    @Test
    public void testUpdateDestination_NotFound() {
        Long destinationId = 1L;
        DestinationRequest request = getDestinationRequest();

        when(destinationRepository.findById(destinationId)).thenReturn(java.util.Optional.empty());

        DestinationException thrownException = assertThrows(
                DestinationException.class,
                () -> destinationService.updateDestination(destinationId, request)
        );

        assertEquals("Destination not found with id: " + destinationId, thrownException.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, thrownException.getStatus());

        verify(destinationRepository, times(1)).findById(destinationId);
        verify(destinationRepository, never()).save(any());
        verify(objectMapper, never()).convertValue(request, Destination.class);
    }
}
