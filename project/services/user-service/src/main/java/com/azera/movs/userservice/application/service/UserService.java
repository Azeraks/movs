package com.azera.movs.userservice.application.service;

import com.azera.movs.userservice.application.port.in.UserManagementPort;
import com.azera.movs.userservice.application.port.out.UserRepository;
import com.azera.movs.userservice.application.port.out.UserStoragePort;
import com.azera.movs.userservice.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class UserService implements UserManagementPort {

    private final UserStoragePort storagePort;

    @Override
    public void register(User user) {
        storagePort.save();
    }

    @Override
    public User findById(UUID id) {
        return null;
    }

    @Override
    public User findByDiscordId(String id) {
        return null;
    }

    @Override
    public boolean userExists(String id) {
        return false;
    }

}
