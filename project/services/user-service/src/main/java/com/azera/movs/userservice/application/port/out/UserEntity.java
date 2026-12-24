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


    //for hibernate, reflection
    protected UserEntity() {}

    public UserEntity(UUID id, String discordId) {
        this.userId = id;
        this.discordId = discordId;
    }
}
