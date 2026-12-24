package com.azera.movs.userservice.application.port.out;

import com.azera.movs.userservice.domain.User;

import java.util.Optional;
import java.util.UUID;

public interface UserStoragePort {
    User save(User user);
    Optional<User> findById(UUID id);
    boolean findByDiscordId(String discordId);
}
