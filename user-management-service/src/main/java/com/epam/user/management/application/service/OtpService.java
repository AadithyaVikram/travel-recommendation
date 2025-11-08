package com.epam.user.management.application.service;

import com.epam.user.management.application.dto.response.Response;

public interface OtpService {
    Response sendOtp(String email, String type);
    Response validateOtp(String email, String otp);
}