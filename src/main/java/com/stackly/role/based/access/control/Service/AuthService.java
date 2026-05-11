package com.stackly.role.based.access.control.Service;

import com.stackly.role.based.access.control.Dto.AuthResponseDto;
import com.stackly.role.based.access.control.Dto.LoginRequestDto;
import com.stackly.role.based.access.control.Dto.RegisterRequestDto;

public interface AuthService {

    String register(RegisterRequestDto request);

    AuthResponseDto login(LoginRequestDto request);
}
