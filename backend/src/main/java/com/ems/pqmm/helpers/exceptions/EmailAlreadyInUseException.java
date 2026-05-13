package com.ems.pqmm.helpers.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;

import com.ems.pqmm.helpers.ApiBusinessException;
import com.ems.pqmm.resources.ErrorResource;

public class EmailAlreadyInUseException extends ApiBusinessException {

    public EmailAlreadyInUseException() {
        super(HttpStatus.CONFLICT, new ErrorResource("Email is already in use", Map.of("code", "EMAIL_ALREADY_IN_USE")));
    }
}
