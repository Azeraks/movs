package com.azera.movs.userservice.adapter.out;

import com.azera.movs.userservice.adapter.out.mapper.UserMapper;
import com.azera.movs.userservice.application.port.out.UserEntity;
import com.azera.movs.userservice.application.port.out.UserRepository;
import com.azera.movs.userservice.application.port.out.UserStoragePort;
import com.azera.movs.userservice.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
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
    public Optional<User> findById(UUID id) {
        return null;
    }

    @Override
    public boolean findByDiscordId(String discordId) {
        return userRepository.findBy()
    }
}
