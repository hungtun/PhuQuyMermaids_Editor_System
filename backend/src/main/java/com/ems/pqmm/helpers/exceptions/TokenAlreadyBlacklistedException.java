package com.ems.pqmm.helpers.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;

import com.ems.pqmm.helpers.ApiBusinessException;
import com.ems.pqmm.resources.ErrorResource;

public class TokenAlreadyBlacklistedException extends ApiBusinessException {

    public TokenAlreadyBlacklistedException() {
        super(HttpStatus.CONFLICT, new ErrorResource("Token has already been blacklisted", Map.of("code", "TOKEN_ALREADY_BLACKLISTED")));
    }
}
