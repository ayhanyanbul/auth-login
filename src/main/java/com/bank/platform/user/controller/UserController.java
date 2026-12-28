package com.bank.platform.user.controller;

import com.bank.platform.common.ApiPaths;
import com.bank.platform.common.ApiResponse;
import com.bank.platform.user.dto.UserRequest;
import com.bank.platform.user.dto.UserResponse;
import com.bank.platform.user.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiPaths.Users.ROOT)
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PreAuthorize("hasAuthority('USER_MODERATE') and (!#request.roles().contains('ROLE_ADMIN') or hasRole('ADMIN'))")
    @PostMapping(ApiPaths.Users.CREATE)
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody UserRequest request){
        UserResponse created = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(created));
    }

}
