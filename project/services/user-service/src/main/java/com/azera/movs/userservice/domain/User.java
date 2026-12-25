package com.azera.movs.userservice.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class User {

    private UUID id;
    private String discordId;
    private String local;
    private Instant createdAt;


    public User(UUID id, String discordId, String local) {
        this.id = id;
        this.discordId = discordId;
        this.local = local;
    }

    public User(UUID id, String discordId, String local, Instant createdAt) {
        this(id, discordId, local);
        this.createdAt = createdAt;
    }

    public User(String discordId, String local) {
        this.discordId = discordId;
        this.local = local;
    }
}
