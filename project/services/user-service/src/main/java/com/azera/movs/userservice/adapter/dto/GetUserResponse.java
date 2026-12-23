package com.azera.movs.userservice.adapter.dto;

import java.util.UUID;

public record GetUserResponse(
        UUID id,
        String discordId,
        String userName,
        String globalName,
        String avatar
) {}
