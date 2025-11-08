package com.epam.user.management.application.controller;

import com.epam.user.management.application.dto.response.Response;
import com.epam.user.management.application.service.OtpService;
import jakarta.validation.constraints.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("v1/users")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService otpService;
    @PostMapping("send-otp")
    public Response sendOtp(@RequestParam("email") @Email String email, @RequestParam(value = "type",defaultValue = "register") String type) {
        return otpService.sendOtp(email,type);
    }

    @PostMapping("validate-otp")
    public Response validateOtp(@RequestParam("email") @Email String email, @RequestParam("otp") String otp) {
        return otpService.validateOtp(email, otp);
    }
}