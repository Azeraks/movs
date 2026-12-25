package com.azera.movs.userservice.adapter.dto;

import java.time.Instant;
import java.util.UUID;

public record GetUserResponse(
        UUID id,
        String discordId,
        Instant createdAt
) {}
