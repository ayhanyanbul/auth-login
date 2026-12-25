package com.bank.platform.access.service;

import com.bank.platform.access.dto.RoleRequest;
import com.bank.platform.access.dto.RoleResponse;
import com.bank.platform.access.model.Role;
import com.bank.platform.access.repository.RoleRepository;
import com.bank.platform.common.ConflictException;
import com.bank.platform.common.NotFoundException;
import com.bank.platform.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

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
}
