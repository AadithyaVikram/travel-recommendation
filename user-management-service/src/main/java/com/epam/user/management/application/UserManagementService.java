package com.epam.user.management.application;

import com.epam.user.management.application.config.RsaConfigurationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(RsaConfigurationProperties.class)
public class UserManagementService {
    public static void main(String[] args) {

        SpringApplication.run(UserManagementService.class, args);
    }
}