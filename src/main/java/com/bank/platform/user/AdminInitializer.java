package com.bank.platform.user;

import com.bank.platform.user.dto.UserRequest;
import com.bank.platform.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {

    private final UserService userService;

    @Value("${app.admin.password:}")
    private String password;

    @Override
    public void run(ApplicationArguments args) {
        if (password.isBlank() || userService.findByUsername("admin").isPresent()) {
            return;
        }
        userService.createUser(new UserRequest(
                "admin", "System", "Admin", "admin@bank.local",
                Set.of("ROLE_ADMIN"), password));
    }
}