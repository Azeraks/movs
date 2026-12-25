package com.azera.movs.userservice.application.port.in;

import com.azera.movs.userservice.domain.User;

import java.util.UUID;

public interface UserManagementPort {

    User register(String discordId, String local);
    User findById(UUID id);
    User findByDiscordId(String id);
    boolean userExists(String id);



    //deleteUser
    //getCreatedAt
    //update(UUID, UpdateUserDetailsRequestDTO)
}
