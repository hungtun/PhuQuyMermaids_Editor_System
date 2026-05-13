package com.ems.pqmm.modules.user.services.interfaces;

import com.ems.pqmm.modules.user.dtos.requests.LoginRequest;
import com.ems.pqmm.modules.user.dtos.requests.RegisterRequest;
import com.ems.pqmm.modules.user.dtos.responses.LoginResponse;

public interface IAuthService {

    LoginResponse authenticate(LoginRequest request);

    LoginResponse register(RegisterRequest request);
}
