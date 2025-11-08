package com.epam.user.management.application.service;

import com.epam.user.management.application.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TokenService {
    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    public String generateToken(Authentication authentication) {
        String role = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(","));

        String email=((User)authentication.getPrincipal()).getEmail();
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .issuer("Epam")
                .issuedAt(Instant.now())
                .subject(email)
                .claim("scope", role)
                .expiresAt(Instant.now().plus(3, ChronoUnit.HOURS))
                .build();
        return jwtEncoder.encode(JwtEncoderParameters.from(jwtClaimsSet)).getTokenValue();
    }

    public String getEmailFromToken(String jwtToken){
        Jwt jwt = jwtDecoder.decode(jwtToken.substring(7));
        return jwt.getClaim("sub");
    }
}