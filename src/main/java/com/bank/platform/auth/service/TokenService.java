package com.bank.platform.auth.service;

import com.bank.platform.auth.dto.LoginResponse;
import com.bank.platform.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import java.util.List;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtEncoder jwtEncoder;

    public LoginResponse createToken(User user, boolean remember) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(remember ? Duration.ofHours(8) : Duration.ofMinutes(15));

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("bank-api")
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(user.getId().toString())
                .claim("username", user.getUsername())
                .claim("roles", List.of(user.getRole().name()))
                .build();

        String token = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        return new LoginResponse(token, "Bearer", expiresAt);
    }
}