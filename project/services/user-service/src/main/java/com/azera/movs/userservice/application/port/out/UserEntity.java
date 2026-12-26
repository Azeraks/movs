package com.azera.movs.userservice.application.port.out;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="users")
public class UserEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID userId;

    @Column(nullable = false, unique = true)
    private String discordId;

    private String local;

    @CreationTimestamp
    private Instant createdAt;

    //for hibernate, reflection
    protected UserEntity() {}


    public UserEntity(UUID id, String discordId, String local) {
        this.userId = id;
        this.discordId = discordId;
        this.local = local;
    }
}
