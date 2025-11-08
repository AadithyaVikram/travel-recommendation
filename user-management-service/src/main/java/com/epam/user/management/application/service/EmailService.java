package com.epam.user.management.application.service;

public interface EmailService {
    void sendOtpEmail(String toEmail, String otp);
}