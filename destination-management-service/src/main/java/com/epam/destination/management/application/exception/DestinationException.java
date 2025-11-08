package com.epam.destination.management.application.exception;

import org.springframework.http.HttpStatus;


public class DestinationException extends RuntimeException{
    private final HttpStatus status;

    public DestinationException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
