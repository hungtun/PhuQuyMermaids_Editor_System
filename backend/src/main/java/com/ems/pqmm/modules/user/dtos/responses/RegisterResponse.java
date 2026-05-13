package com.ems.pqmm.modules.user.dtos.responses;
import com.ems.pqmm.modules.user.dtos.UserDto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class RegisterResponse {
    private final String token;
    private final UserDto user;
}
