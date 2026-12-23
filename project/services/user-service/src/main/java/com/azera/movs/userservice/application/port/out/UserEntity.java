package com.azera.movs.userservice.application.port.out;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="users")
public class UserEntity {

    @Id
    private UUID userId;

    private String discordId;
    private String userName;
    private String globalName;
    private String avatar;

    //for hibernate, reflection
    protected UserEntity() {}

    public UserEntity(UUID id, String discordId, String name, String globalName, String avatar) {
        this.userId = id;
        this.discordId = discordId;
        this.userName = name;
        this.globalName = globalName;
        this.avatar = avatar;
    }
}
