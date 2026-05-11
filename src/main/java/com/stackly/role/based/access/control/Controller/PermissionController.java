package com.stackly.role.based.access.control.Controller;

import com.stackly.role.based.access.control.Dto.PermissionRequestDto;
import com.stackly.role.based.access.control.Entity.Permission;
import com.stackly.role.based.access.control.Service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping ("permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Permission> createPermission (@RequestBody PermissionRequestDto permissionRequestDto){
        Permission savedPermission = permissionService.createPermission(permissionRequestDto);
        return new ResponseEntity<>(savedPermission, HttpStatus.CREATED);
    }

    @GetMapping
     @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<Permission>> getAllPermission(){
        List<Permission> savedPermission = permissionService.getAllPermission();
        return ResponseEntity.ok(savedPermission);
    }
}
