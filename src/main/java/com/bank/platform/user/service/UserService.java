package com.bank.platform.user.service;

import com.bank.platform.common.ConflictException;
import com.bank.platform.user.model.Role;
import com.bank.platform.user.model.User;
import com.bank.platform.user.dto.UserRequest;
import com.bank.platform.user.dto.UserResponse;
import com.bank.platform.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse createUser(UserRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new ConflictException("user.usernameInUse", request.username());
        }

        String email = request.email().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("user.emailInUse", email);
        }

        User user = User.builder()
                .username(request.username())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(email)
                .role(request.role())
                .passwordHash(passwordEncoder.encode(request.password()))
                .build();

        User saved = userRepository.save(user);

        return UserResponse.from(saved);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
