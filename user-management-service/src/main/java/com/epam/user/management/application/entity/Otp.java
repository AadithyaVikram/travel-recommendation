package com.epam.user.management.application.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "otps")
public class Otp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "otp_id")
    private Long otpId;

    @Column(nullable = false, name = "email", unique = true)
    private String email;

    @Column(nullable = false, name = "otp_value")
    private String otpValue;

    @Column(nullable = false, name = "timestamp")
    private LocalDateTime timestamp;

    @Column(name = "verified")
    private boolean verified;
}