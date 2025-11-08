package com.epam.destination.management.application.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.http.HttpStatus;


@Getter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Setter
public class Response {
    HttpStatus status;
    String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Object data;
}
