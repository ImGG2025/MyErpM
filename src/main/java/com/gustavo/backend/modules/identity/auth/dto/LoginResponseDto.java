package com.gustavo.backend.modules.identity.auth.dto;

import java.util.List;

public record LoginResponseDto(
        String token,
        String type,
        String username,
        String email,
        List<String> roles
) {
}
