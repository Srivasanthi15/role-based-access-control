package com.stackly.role.based.access.control.Repository;

import com.stackly.role.based.access.control.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<Object> findByEmail(String email);
}
