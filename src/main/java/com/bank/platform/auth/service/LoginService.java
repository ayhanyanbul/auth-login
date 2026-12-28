package com.bank.platform.auth.service;

import com.bank.platform.common.error.ApiException;
import com.bank.platform.auth.error.AuthErrorCode;
import com.bank.platform.auth.dto.LoginRequest;
import com.bank.platform.auth.dto.LoginResponse;
import com.bank.platform.user.model.User;
import com.bank.platform.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public LoginResponse login(LoginRequest request) {
        User user = userService.findByUsername(request.username())
                .filter(User::isEnabled)
                .filter(u -> passwordEncoder.matches(request.password(), u.getPasswordHash()))
                .orElseThrow(() -> new ApiException(AuthErrorCode.INVALID_CREDENTIALS));

        return tokenService.createToken(user, Boolean.TRUE.equals(request.remember()));
    }
}