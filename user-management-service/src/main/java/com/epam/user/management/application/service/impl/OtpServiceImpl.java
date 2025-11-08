package com.epam.user.management.application.service.impl;

import com.epam.user.management.application.dto.response.Response;
import com.epam.user.management.application.entity.Otp;
import com.epam.user.management.application.entity.User;
import com.epam.user.management.application.exception.UserException;
import com.epam.user.management.application.repository.OtpRepository;
import com.epam.user.management.application.repository.UserRepository;
import com.epam.user.management.application.service.EmailService;
import com.epam.user.management.application.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final EmailService emailService;
    @Override
    public Response sendOtp(String email, String type) {
        Optional<User> existingUser = userRepository.findByEmail(email);

        if (existingUser.isPresent() && !type.equalsIgnoreCase("forgot")) {
            throw new RuntimeException("User already registered with this email.");
        }
        String otp = generateOTP();
        saveOrUpdateOtp(email, otp);
        emailService.sendOtpEmail(email, otp);
        return Response.builder()
                .status(HttpStatus.OK)
                .message("OTP sent to your email. Please verify within 10 minutes.")
                .build();
    }

    @Override
    public Response validateOtp(String email, String otp) {
        Otp storedOtp = otpRepository.findByEmail(email)
                .orElseThrow(() -> new UserException("No OTP request found for this email", HttpStatus.NOT_FOUND));

        if (LocalDateTime.now().isAfter(storedOtp.getTimestamp().plusMinutes(10))) {
            otpRepository.delete(storedOtp);
            throw new UserException("OTP has expired", HttpStatus.BAD_REQUEST);
        }

        if (!storedOtp.getOtpValue().equals(otp)) {
            throw new UserException("Invalid OTP", HttpStatus.BAD_REQUEST);
        }

        storedOtp.setVerified(true);
        otpRepository.save(storedOtp);
        return Response.builder()
                .status(HttpStatus.OK)
                .message("OTP validated successfully")
                .build();
    }
    private void saveOrUpdateOtp(String email, String otp) {
        Otp existingOtp = otpRepository.findByEmail(email).orElse(null);

        Otp otpEntity = Otp.builder()
                .otpId(existingOtp != null ? existingOtp.getOtpId() : null)
                .email(email)
                .otpValue(otp)
                .timestamp(LocalDateTime.now())
                .verified(false)
                .build();
        otpRepository.save(otpEntity);
    }
    private static String generateOTP() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }
}