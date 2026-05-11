package com.stackly.role.based.access.control.Controller;

import com.stackly.role.based.access.control.Dto.RoleRequestDto;
import com.stackly.role.based.access.control.Entity.Role;
import com.stackly.role.based.access.control.Service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping
    public ResponseEntity<Role> createRole (@RequestBody RoleRequestDto roleRequestDto){
    Role savedRole =roleService.createRole(roleRequestDto);
    return new ResponseEntity<>(savedRole, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles (){
        List<Role> roles = roleService.getAllRoles();
        return ResponseEntity.ok(roles);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRole(@PathVariable ("id") Long roleId){
        roleService.deleteRole(roleId);
        return ResponseEntity.ok("Role deleted Successfully");
    }

    @PostMapping("/{roleId}/permissions/{permissionId}")
    public Role assignPermissionToRole(@PathVariable Long roleId, @PathVariable Long permissionId) {

        return roleService.assignPermissionToRole(roleId, permissionId);
    }

}
