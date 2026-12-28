package com.bank.platform.access.service;

import com.bank.platform.common.error.ApiException;
import com.bank.platform.access.error.AccessErrorCode;
import com.bank.platform.access.dto.*;
import com.bank.platform.access.model.Permission;
import com.bank.platform.access.model.Role;
import com.bank.platform.access.repository.PermissionRepository;
import com.bank.platform.access.repository.RoleRepository;
import com.bank.platform.common.PageData;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public RoleResponse newRole(RoleRequest request){
        if(roleRepository.existsByName(request.name())){
            throw new ApiException(AccessErrorCode.ROLE_NAME_IN_USE, request.name());
        }

        Role role = Role.builder()
                .name(request.name())
                .build();
        Role saved = roleRepository.save(role);
        return RoleResponse.from(saved);
    }

    public PageData<RoleResponse> getAllRoles(Pageable pageable) {
        return PageData.from(roleRepository.findAll(pageable).map(RoleResponse::from));
    }

    public Set<Role> findByNames(Set<String> names) {
        List<Role> roles = roleRepository.findByNameIn(names);
        if (roles.size() != names.size()) {
            throw new ApiException(AccessErrorCode.ROLE_NOT_FOUND);
        }
        return new HashSet<>(roles);
    }


    private List<Permission> findPermissions(Set<String> names) {
        List<Permission> permissions = permissionRepository.findByNameIn(names);
        if (permissions.size() != names.size()) {
            throw new ApiException(AccessErrorCode.PERMISSION_NOT_FOUND);
        }
        return permissions;
    }

    @Transactional
    public PermissionResponse addPermissions(PermissionRequest request){
        Role role = roleRepository.findById(request.roleId()).orElseThrow(() -> new ApiException(AccessErrorCode.ROLE_NOT_FOUND));
        if ("ROLE_ADMIN".equals(role.getName())) {
            throw new ApiException(AccessErrorCode.ROLE_PROTECTED);
        }
        List<Permission> permissions = findPermissions(request.permissions());
        role.getPermissions().addAll(permissions);
        return PermissionResponse.from(role);
    }

    public PageData<PermissionItem> getAllPermissions(Pageable pageable) {
        return PageData.from(permissionRepository.findAll(pageable).map(PermissionItem::from));
    }

    @Transactional
    public PermissionResponse removePermission(PermissionRequest request) {
        Role role = roleRepository.findById(request.roleId()).orElseThrow(() -> new ApiException(AccessErrorCode.ROLE_NOT_FOUND));
        if ("ROLE_ADMIN".equals(role.getName())) {
            throw new ApiException(AccessErrorCode.ROLE_PROTECTED);
        }
        List<Permission> permissions = findPermissions(request.permissions());
        permissions.forEach(role.getPermissions()::remove);
        return PermissionResponse.from(role);
    }


}
