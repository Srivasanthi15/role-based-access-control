package com.stackly.role.based.access.control.Controller;

import com.stackly.role.based.access.control.Dto.UserResponseDto;
import com.stackly.role.based.access.control.Entity.User;
import com.stackly.role.based.access.control.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser (@RequestBody UserResponseDto userResponseDto){
        User savedUser = userService.createUser(userResponseDto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<User>> getAllUser (){
        List<User> savedUsers = userService.getAllUsers();
        return ResponseEntity.ok(savedUsers);
    }


}
