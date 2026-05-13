package com.ems.pqmm.modules.user.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ems.pqmm.domain.entities.User;
import com.ems.pqmm.helpers.ApiBusinessException;
import com.ems.pqmm.helpers.exceptions.AccountDisabledException;
import com.ems.pqmm.helpers.exceptions.EmailAlreadyInUseException;
import com.ems.pqmm.modules.user.dtos.UserDto;
import com.ems.pqmm.modules.user.dtos.requests.LoginRequest;
import com.ems.pqmm.modules.user.dtos.requests.RegisterRequest;
import com.ems.pqmm.modules.user.dtos.responses.LoginResponse;
import com.ems.pqmm.modules.user.repositories.UserRepository;
import com.ems.pqmm.modules.user.services.interfaces.IAuthService;
import com.ems.pqmm.services.BaseService;
import com.ems.pqmm.services.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService extends BaseService implements IAuthService {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);
    private final JwtService jwtService;
    private  final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Override
    public LoginResponse authenticate(LoginRequest request) {
        try {
            User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                    () -> new BadCredentialsException("Email or password is incorrect"));
            if (!user.isActive()) {
                throw new AccountDisabledException();
            }
            if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
                throw new BadCredentialsException("Email or password is incorrect");
            }
            UserDto userDto = new UserDto(user.getId(), user.getEmail(), user.getFullName(), user.getAvatarUrl(), user.getRoleNames());
            String token = jwtService.generateToken(user.getId(), user.getEmail());
            return new LoginResponse(token, userDto); // client luu token nay de gui cung moi request sau nay 
        } catch (BadCredentialsException e) {
            logger.warn("Authentication failed: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public LoginResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyInUseException();
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        UserDto userDto = new UserDto(user.getId(), user.getEmail(), user.getFullName(), user.getAvatarUrl(), user.getRoleNames());
        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return new LoginResponse(token, userDto);
    }  
}
