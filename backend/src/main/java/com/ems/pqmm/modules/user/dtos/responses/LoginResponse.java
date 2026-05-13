package com.ems.pqmm.modules.user.dtos.responses;

import com.ems.pqmm.modules.user.dtos.UserDto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data
public class LoginResponse {
    private final String token;
    private final UserDto user;
}
