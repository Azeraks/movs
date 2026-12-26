package com.azera.movs.userservice.application.port.out;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {

    Optional<UserEntity> findByUserId(UUID id);
    Optional<UserEntity> findByDiscordId(String discordId);
    void deleteById(UUID id);
    boolean existsByDiscordId(String discordId);

}
