package com.azera.movs.userservice.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class User {

    private UUID id;
    private String discordId;
    private String userName;
    private String globalName;
    private String avatar;


    public User(UUID id, String discordId, String userName, String globalName, String avatar) {
        this.id = id;
        this.discordId = discordId;
        this.userName = userName;
        this.globalName = globalName;
        this.avatar = avatar;
    }

    public User(String discordId, String userName, String globalName, String avatar) {
        this.setId(UUID.randomUUID());
        this.discordId = discordId;
        this.userName = userName;
        this.globalName = globalName;
        this.avatar = avatar;
    }
}
