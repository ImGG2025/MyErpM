package com.gustavo.backend.modules.identity.auth.service;

import com.gustavo.backend.modules.identity.auth.dto.LoginRequestDto;
import com.gustavo.backend.modules.identity.auth.dto.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto loginRequestDto);
}
