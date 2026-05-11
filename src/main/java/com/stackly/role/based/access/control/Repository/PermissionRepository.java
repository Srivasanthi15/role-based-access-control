package com.stackly.role.based.access.control.Repository;

import com.stackly.role.based.access.control.Entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission,Long> {
}
