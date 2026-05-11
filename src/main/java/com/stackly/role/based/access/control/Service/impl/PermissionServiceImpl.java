package com.stackly.role.based.access.control.Service.impl;

import com.stackly.role.based.access.control.Dto.PermissionRequestDto;
import com.stackly.role.based.access.control.Entity.Permission;
import com.stackly.role.based.access.control.Repository.PermissionRepository;
import com.stackly.role.based.access.control.Service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public Permission createPermission(PermissionRequestDto permissionRequestDto) {
        Permission permission = new Permission();
        permission.setName(permissionRequestDto.getName());
        return permissionRepository.save(permission);
    }

    @Override
    public List<Permission> getAllPermission() {
        List<Permission> permissions = permissionRepository.findAll();
        return permissions;
    }
}
