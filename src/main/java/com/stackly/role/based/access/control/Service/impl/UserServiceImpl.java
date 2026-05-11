package com.stackly.role.based.access.control.Service.impl;

import com.stackly.role.based.access.control.Dto.UserResponseDto;
import com.stackly.role.based.access.control.Entity.Role;
import com.stackly.role.based.access.control.Entity.User;
import com.stackly.role.based.access.control.Repository.RoleRepository;
import com.stackly.role.based.access.control.Repository.UserRepository;
import com.stackly.role.based.access.control.Service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public User createUser(UserResponseDto userResponseDto) {
        User user = new User();
        user.setName(userResponseDto.getName());
        user.setEmail(userResponseDto.getEmail());
        user.setPassword("1234");
        Role role = (Role) roleRepository.findByName("USER").orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRoles(Set.of(role));
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users;
    }
}
