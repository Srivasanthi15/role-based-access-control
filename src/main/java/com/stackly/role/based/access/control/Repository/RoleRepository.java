package com.stackly.role.based.access.control.Repository;

import com.stackly.role.based.access.control.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Object> findByName(String user);
}
