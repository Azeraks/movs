package com.azera.movs.userservice.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class User {

    private UUID id;
    private String discordId;


    public User(UUID id, String discordId) {
        this.id = id;
        this.discordId = discordId;
    }

    public User(String discordId) {
        this.setId(UUID.randomUUID());
        this.discordId = discordId;
    }
}
