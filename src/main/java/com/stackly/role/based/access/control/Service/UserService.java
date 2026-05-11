package com.stackly.role.based.access.control.Service;



import com.stackly.role.based.access.control.Dto.UserResponseDto;
import com.stackly.role.based.access.control.Entity.User;

import java.util.List;

public interface UserService {

    User createUser (UserResponseDto userResponseDto);

    List<User> getAllUsers();

}
