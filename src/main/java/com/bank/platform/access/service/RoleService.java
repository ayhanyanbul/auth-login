package com.bank.platform.access.service;

import com.bank.platform.access.dto.*;
import com.bank.platform.access.model.Permission;
import com.bank.platform.access.model.Role;
import com.bank.platform.access.repository.PermissionRepository;
import com.bank.platform.access.repository.RoleRepository;
import com.bank.platform.common.ConflictException;
import com.bank.platform.common.NotFoundException;
import com.bank.platform.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public RoleResponse newRole(RoleRequest request){
        if(roleRepository.existsByName(request.name())){
            throw new ConflictException("role.nameInUse", request.name());
        }

        Role role = Role.builder()
                .name(request.name())
                .build();
        Role saved = roleRepository.save(role);
        return RoleResponse.from(saved);
    }

    public Set<Role> findByNames(Set<String> names) {
        List<Role> roles = roleRepository.findByNameIn(names);
        if (roles.size() != names.size()) {
            throw new NotFoundException("role.notFound");
        }
        return new HashSet<>(roles);
    }

    @Transactional
    public PermissionResponse addPermissions(PermissionRequest request){
        Role role = roleRepository.findById(request.roleId()).orElseThrow(() -> new NotFoundException("role.notFound"));
        List<Permission> permissions = permissionRepository.findByNameIn(request.permissions());
        if (permissions.size() != request.permissions().size()) {
            throw new NotFoundException("permission.notFound");
        }
        role.getPermissions().addAll(permissions);
        return PermissionResponse.from(role);
    }

    @Transactional
    public PermissionResponse removePermission(PermissionRequest request) {
        Role role = roleRepository.findById(request.roleId()).orElseThrow(() -> new NotFoundException("role.notFound"));
        role.getPermissions().removeIf(p -> request.permissions().contains(p.getName()));
        return PermissionResponse.from(role);
    }
}
