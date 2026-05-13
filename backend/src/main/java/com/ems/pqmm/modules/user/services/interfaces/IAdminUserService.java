package com.ems.pqmm.modules.user.services.interfaces;

import java.util.List;

import com.ems.pqmm.modules.user.dtos.requests.AdminCreateUserResquest;
import com.ems.pqmm.modules.user.dtos.requests.AdminPatchRoleRequest;
import com.ems.pqmm.modules.user.dtos.requests.AdminUpdateUserRequest;
import com.ems.pqmm.modules.user.dtos.responses.AdminUserResponse;


public interface IAdminUserService {

    List<AdminUserResponse> listAll();

    AdminUserResponse create(AdminCreateUserResquest request);

    AdminUserResponse update(Long id, AdminUpdateUserRequest request);

    void softDelete(Long id);

    AdminUserResponse changeRole(Long id, AdminPatchRoleRequest request);
}
