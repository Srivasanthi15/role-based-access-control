package com.stackly.role.based.access.control.Service;

import com.stackly.role.based.access.control.Dto.PermissionRequestDto;
import com.stackly.role.based.access.control.Entity.Permission;

import java.util.List;

public interface PermissionService {

    Permission createPermission(PermissionRequestDto permissionRequestDto);

    List<Permission> getAllPermission();
}
