package com.azera.movs.userservice.application.port.in;


import com.azera.movs.userservice.adapter.dto.RegisterUserRequest;
import com.azera.movs.userservice.domain.User;

import java.util.UUID;

public interface UserManagementPort {

    User register(String discordId);
    User findById(UUID id);
    boolean userExists(String id);



    //deleteUser
    //getCreatedAt
    //update(UUID, UpdateUserDetailsRequestDTO)
}
