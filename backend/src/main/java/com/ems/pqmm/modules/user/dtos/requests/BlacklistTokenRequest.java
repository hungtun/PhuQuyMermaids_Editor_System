package com.ems.pqmm.modules.user.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BlacklistTokenRequest {
    @NotBlank(message = "Token must not be blank")
    private String token;
}
