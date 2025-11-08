package com.epam.user.management.application.dto.response;

import com.epam.user.management.application.entity.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserResponse {

    private Long userId;

    private String username;


    private String email;


    private String mobile;

    private List<RoleResponse> roles;
}
