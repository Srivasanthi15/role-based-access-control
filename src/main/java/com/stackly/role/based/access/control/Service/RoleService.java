package com.stackly.role.based.access.control.Service;

import com.stackly.role.based.access.control.Dto.RoleRequestDto;
import com.stackly.role.based.access.control.Entity.Role;

import java.util.List;

public interface RoleService {

    Role createRole (RoleRequestDto roleRequestDto);

    List <Role> getAllRoles();

    void deleteRole (Long roleId);

    Role assignPermissionToRole(Long roleId, Long permissionId);
}
