package com.bank.platform.access.controller;

import com.bank.platform.access.dto.PermissionRequest;
import com.bank.platform.access.dto.PermissionResponse;
import com.bank.platform.access.dto.RoleRequest;
import com.bank.platform.access.dto.RoleResponse;
import com.bank.platform.access.service.RoleService;
import com.bank.platform.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PreAuthorize("hasAuthority('USER_MODERATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<RoleResponse>> newRole(@Valid @RequestBody RoleRequest request) {
        RoleResponse created = roleService.newRole(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(created));
    }

    @PreAuthorize("hasAuthority('USER_MODERATE')")
    @PostMapping("/permissions")
    public ResponseEntity<ApiResponse<PermissionResponse>> addPermissions(@Valid @RequestBody PermissionRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(roleService.addPermissions(request)));
    }

    @PreAuthorize("hasAuthority('USER_MODERATE')")
    @PostMapping("/permissions/delete")
    public ResponseEntity<ApiResponse<PermissionResponse>> removePermission(@Valid @RequestBody PermissionRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(roleService.removePermission(request)));
    }

}
