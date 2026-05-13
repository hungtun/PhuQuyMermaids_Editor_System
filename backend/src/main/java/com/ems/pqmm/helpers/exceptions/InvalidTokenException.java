package com.ems.pqmm.helpers.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;

import com.ems.pqmm.helpers.ApiBusinessException;
import com.ems.pqmm.resources.ErrorResource;

public class InvalidTokenException extends ApiBusinessException {

    public InvalidTokenException() {
        super(HttpStatus.BAD_REQUEST, new ErrorResource("Invalid token", Map.of("code", "INVALID_TOKEN")));
    }
}
