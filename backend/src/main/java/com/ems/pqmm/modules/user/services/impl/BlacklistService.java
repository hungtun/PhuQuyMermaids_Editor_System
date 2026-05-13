package com.ems.pqmm.modules.user.services.impl;

import java.time.ZoneId;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.ems.pqmm.domain.entities.BlacklistedToken;
import com.ems.pqmm.modules.user.dtos.requests.BlacklistTokenRequest;
import com.ems.pqmm.modules.user.dtos.responses.BlacklistTokenResponse;
import com.ems.pqmm.modules.user.repositories.BlacklistedTokenRepository;
import com.ems.pqmm.services.JwtService;
import com.ems.pqmm.helpers.exceptions.InvalidTokenException;
import com.ems.pqmm.helpers.exceptions.TokenAlreadyBlacklistedException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BlacklistService {
    
    private static final Logger logger = LoggerFactory.getLogger(BlacklistService.class);
    private final BlacklistedTokenRepository blacklistedTokenRepository;
    private final JwtService jwtService;

    public BlacklistTokenResponse create(BlacklistTokenRequest request){
        try {
            if(blacklistedTokenRepository.existsByToken(request.getToken())){
                throw new TokenAlreadyBlacklistedException();
            }
            Claims claims = jwtService.getAllClaimsFromToken(request.getToken());

            Long userId = Long.valueOf(claims.getSubject());
            Date expiryDate = claims.getExpiration();
            BlacklistedToken blacklistedToken = new BlacklistedToken();
            blacklistedToken.setToken(request.getToken());
            blacklistedToken.setUserId(userId);
            blacklistedToken.setExpiryDate(expiryDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
            BlacklistedToken saved =  blacklistedTokenRepository.save(blacklistedToken);

            return new BlacklistTokenResponse(
                saved.getId(),
                saved.getUserId(),
                "Token has been blacklisted successfully",
                saved.getToken()
            );
                    
        } catch (JwtException | IllegalArgumentException e) {
            logger.warn("Invalid token for blacklist: {}", e.getMessage());
            throw new InvalidTokenException();
        }
    }
}
