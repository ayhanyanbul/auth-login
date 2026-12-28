package com.bank.platform.access.repository;

import com.bank.platform.access.model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface PermissionRepository extends JpaRepository<Permission, UUID> {
    List<Permission> findByNameIn(Collection<String> names);
}
