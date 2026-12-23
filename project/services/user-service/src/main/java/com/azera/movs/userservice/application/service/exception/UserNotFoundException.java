package com.azera.movs.userservice.application.service.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String discordId) {
        super("User does not exists: " + discordId);
    }
}
