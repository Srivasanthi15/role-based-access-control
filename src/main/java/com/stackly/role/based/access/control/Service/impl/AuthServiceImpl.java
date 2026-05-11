package com.stackly.role.based.access.control.Service.impl;

import com.stackly.role.based.access.control.Dto.AuthResponseDto;
import com.stackly.role.based.access.control.Dto.LoginRequestDto;
import com.stackly.role.based.access.control.Dto.RegisterRequestDto;
import com.stackly.role.based.access.control.Entity.Role;
import com.stackly.role.based.access.control.Entity.User;
import com.stackly.role.based.access.control.Repository.RoleRepository;
import com.stackly.role.based.access.control.Repository.UserRepository;
import com.stackly.role.based.access.control.Security.JwtUtil;
import com.stackly.role.based.access.control.Service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil,
                           AuthenticationManager authenticationManager) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    // REGISTER
    @Override
    public String register(RegisterRequestDto request) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Default Role
        Role role = (Role) roleRepository.findById(request.getRoleId()).orElseThrow(() -> new RuntimeException("Role role not found"));

        user.setRoles(Set.of(role));

        userRepository.save(user);

        return "User registered successfully";
    }

    // LOGIN
    @Override
    public AuthResponseDto login(LoginRequestDto request) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()
                )
        );

        String token =
                jwtUtil.generateToken(request.getEmail());

        return new AuthResponseDto(token);
    }
}
