package com.stackly.role.based.access.control.Controller;

import com.stackly.role.based.access.control.Dto.AuthResponseDto;
import com.stackly.role.based.access.control.Dto.LoginRequestDto;
import com.stackly.role.based.access.control.Dto.RegisterRequestDto;

import com.stackly.role.based.access.control.Service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // REGISTER
    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequestDto request) {

        return authService.register(request);
    }

    // LOGIN
    @PostMapping("/login")
    public AuthResponseDto login(
            @RequestBody LoginRequestDto request) {

        return authService.login(request);
    }
}