package com.azera.movs.userservice.adapter.out;

import com.azera.movs.userservice.adapter.out.mapper.UserMapper;
import com.azera.movs.userservice.application.port.out.UserEntity;
import com.azera.movs.userservice.application.port.out.UserRepository;
import com.azera.movs.userservice.application.port.out.UserStoragePort;
import com.azera.movs.userservice.application.service.exception.UserNotFoundException;
import com.azera.movs.userservice.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class UserStorageAdapter implements UserStoragePort {

    private final UserRepository userRepository;

    @Override
    public User save(User user) {
        UserEntity entity = UserMapper.toEntity(user);
        return UserMapper.toDomain(userRepository.save(entity));
    }

    @Override
    public User findById(UUID id) {
        UserEntity entity = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id.toString()));
        return UserMapper.toDomain(entity);
    }

    @Override
    public User findByDiscordId(String discordId) {
        UserEntity entity = userRepository.findByDiscordId(discordId).orElseThrow(() -> new UserNotFoundException(discordId));
        return UserMapper.toDomain(entity);
    }
}
