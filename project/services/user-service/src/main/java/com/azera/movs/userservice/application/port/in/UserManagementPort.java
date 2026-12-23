package com.azera.movs.userservice.application.port.in;


import com.azera.movs.userservice.domain.User;

import java.util.List;
import java.util.UUID;

public interface UserManagementPort {

    void register(User user);
    User findById(UUID id);
    User findByDiscordId(String id);
    boolean userExists(String id);
    List<User> getAll();



    //deleteUser
    //getCreatedAt
    //update(UUID, UpdateUserDetailsRequestDTO)
}
