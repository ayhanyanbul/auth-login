package com.bank.platform.access.controller;

import com.bank.platform.access.dto.*;
import com.bank.platform.access.service.RoleService;
import com.bank.platform.common.ApiResponse;
import com.bank.platform.common.PageData;
import com.bank.platform.common.PaginationRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PreAuthorize("hasAuthority('ROLE_MODERATE')")
    @GetMapping
    public ResponseEntity<ApiResponse<PageData<RoleResponse>>> getRoles(@Valid @RequestBody RoleListRequest request){
        Pageable pageable = PaginationRequest.toPageable(request.pagination(), Sort.by("id"));
        PageData<RoleResponse> roles = roleService.getAllRoles(pageable);
        return ResponseEntity.ok(ApiResponse.ok("role.roleListed", roles));
    }

    @PreAuthorize("hasAuthority('ROLE_MODERATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<RoleResponse>> newRole(@Valid @RequestBody RoleRequest request) {
        RoleResponse created = roleService.newRole(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(created));
    }

    @PreAuthorize("hasAuthority('ROLE_MODERATE')")
    @PostMapping("/permissions/list")
    public ResponseEntity<ApiResponse<PageData<PermissionItem>>> getAllPermissions(@Valid @RequestBody PermissionListRequest request){
        Pageable pageable = PaginationRequest.toPageable(request.pagination(), Sort.by("id"));
        PageData<PermissionItem> permissions = roleService.getAllPermissions(pageable);
        return ResponseEntity.ok(ApiResponse.ok("permission.permissionListed", permissions));
    }

    @PreAuthorize("hasAuthority('ROLE_MODERATE')")
    @PostMapping("/permissions")
    public ResponseEntity<ApiResponse<PermissionResponse>> addPermissions(@Valid @RequestBody PermissionRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(roleService.addPermissions(request)));
    }

    @PreAuthorize("hasAuthority('ROLE_MODERATE')")
    @PostMapping("/permissions/delete")
    public ResponseEntity<ApiResponse<PermissionResponse>> removePermission(@Valid @RequestBody PermissionRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(roleService.removePermission(request)));
    }

}
