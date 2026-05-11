package com.stackly.role.based.access.control.Service.impl;

import com.stackly.role.based.access.control.Dto.RoleRequestDto;
import com.stackly.role.based.access.control.Entity.Permission;
import com.stackly.role.based.access.control.Entity.Role;
import com.stackly.role.based.access.control.Exception.ResourceNotFoundException;
import com.stackly.role.based.access.control.Repository.PermissionRepository;
import com.stackly.role.based.access.control.Repository.RoleRepository;
import com.stackly.role.based.access.control.Service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    private final PermissionRepository permissionRepository;

    public RoleServiceImpl(RoleRepository roleRepository,PermissionRepository permissionRepository) {

        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    public Role createRole(RoleRequestDto roleRequestDto) {
        Role role = new Role();
        role.setName(roleRequestDto.getName());
        role.setIsActive(true);
        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        return roles;
    }

    @Override
    public void deleteRole(Long roleId) {
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new ResourceNotFoundException("Role deleted successfully"));
        role.setIsActive(false);
        roleRepository.save(role);
    }

    @Override
    public Role assignPermissionToRole(Long roleId, Long permissionId) {
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new RuntimeException("Role not found"));

        Permission permission = permissionRepository.findById(permissionId).orElseThrow(() -> new RuntimeException("Permission not found"));

        role.getPermissions().add(permission);

        return roleRepository.save(role);

    }
}

