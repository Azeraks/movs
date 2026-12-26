package com.azera.movs.userservice.application.port.out;

import com.azera.movs.userservice.domain.User;

import java.util.UUID;

public interface UserStoragePort {
    User save(User user);
    User findById(UUID id);
    User findByDiscordId(String discordId);
    void deleteById(UUID id);

    boolean userExists(UUID id);
    boolean userExists(String id);
}
