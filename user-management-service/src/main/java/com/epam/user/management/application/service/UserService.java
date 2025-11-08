package com.epam.user.management.application.service;

import com.epam.user.management.application.dto.request.EmailRequest;
import com.epam.user.management.application.dto.request.ProfileRequest;
import com.epam.user.management.application.dto.request.LoginRequest;
import com.epam.user.management.application.dto.request.UserRequest;
import com.epam.user.management.application.dto.response.Response;
import com.epam.user.management.application.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    Response register(UserRequest userRequest, String roles);

    Response login(LoginRequest loginRequest);
    Response updatePassword(String email, String Password);



    Response deleteUser(Long id);

    List<UserResponse> getUsers();

    Response updateUserDetails(ProfileRequest profileRequest, String email);

    Response updateEmail(EmailRequest emailRequest,String email);
}