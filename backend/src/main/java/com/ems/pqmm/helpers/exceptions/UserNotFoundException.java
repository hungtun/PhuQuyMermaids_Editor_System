package com.ems.pqmm.helpers.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;

import com.ems.pqmm.helpers.ApiBusinessException;
import com.ems.pqmm.resources.ErrorResource;

public class UserNotFoundException extends ApiBusinessException {

    public UserNotFoundException() {
        super(HttpStatus.NOT_FOUND, new ErrorResource("User not found", Map.of("code", "USER_NOT_FOUND")));
    }
}
