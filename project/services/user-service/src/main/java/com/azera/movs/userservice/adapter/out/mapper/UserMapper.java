package com.azera.movs.userservice.adapter.out.mapper;

import com.azera.movs.userservice.application.port.out.UserEntity;
import com.azera.movs.userservice.domain.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static User toDomain(UserEntity entity) {
        return new User(
                entity.getUserId(),
                entity.getDiscordId(),
                entity.getUserName(),
                entity.getGlobalName(),
                entity.getAvatar()
        );
    }

    public static UserEntity toEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getDiscordId(),
                user.getUserName(),
                user.getGlobalName(),
                user.getAvatar()
        );
    }
}
