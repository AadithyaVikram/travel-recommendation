package com.epam.user.management.application.dto.response;

import com.epam.user.management.application.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RoleResponse {
    @JsonIgnore
    private Long roleId;

    private String roleName;

    @JsonIgnore
    private List<User> users;
}
