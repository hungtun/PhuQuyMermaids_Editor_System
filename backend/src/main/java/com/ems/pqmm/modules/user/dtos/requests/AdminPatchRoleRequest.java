package com.ems.pqmm.modules.user.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminPatchRoleRequest {
    @NotBlank
    private String roleName;
}
