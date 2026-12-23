package com.azera.movs.userservice.adapter.dto;

public record RegisterUserRequest(
        String discordId,
        String userName,
        String globalName,
        String avatar
) {}
