package com.ems.pqmm.helpers.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;

import com.ems.pqmm.helpers.ApiBusinessException;
import com.ems.pqmm.resources.ErrorResource;

public class AccountDisabledException extends ApiBusinessException {

    public AccountDisabledException() {
        super(HttpStatus.FORBIDDEN, new ErrorResource("Account is disabled", Map.of("code", "ACCOUNT_DISABLED")));
    }
}
