package com.azera.movs.userservice.application.service;

import com.azera.movs.userservice.application.port.in.UserManagementPort;
import com.azera.movs.userservice.application.port.out.UserStoragePort;
import com.azera.movs.userservice.application.service.exception.UserAlreadyExistsException;
import com.azera.movs.userservice.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class UserService implements UserManagementPort {

    private final UserStoragePort storagePort;

    @Override
    public User register(String discordId, String local) {
        if(userExists(discordId)) throw new UserAlreadyExistsException("UserService: User already exists");
        User user = new User(discordId, local);
        return storagePort.save(user);
    }

    @Override
    public User findById(UUID id) {
        return storagePort.findById(id);
    }

    @Override
    public User findByDiscordId(String id) {
        return storagePort.findByDiscordId(id);
    }


    @Override
    public boolean userExists(String id) {

        return false;
    }

}
